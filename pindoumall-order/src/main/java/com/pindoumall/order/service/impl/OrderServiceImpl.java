package com.pindoumall.order.service.impl;

import cn.hutool.core.util.IdUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.pindoumall.common.exception.BusinessException;
import com.pindoumall.order.dto.OrderCreateDTO;
import com.pindoumall.order.dto.OrderItemDTO;
import com.pindoumall.order.entity.Order;
import com.pindoumall.order.entity.OrderItem;
import com.pindoumall.order.enums.OrderStatus;
import com.pindoumall.order.mapper.OrderItemMapper;
import com.pindoumall.order.mapper.OrderMapper;
import com.pindoumall.order.service.OrderService;
import com.pindoumall.order.vo.OrderItemVO;
import com.pindoumall.order.vo.OrderVO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderMapper orderMapper;
    private final OrderItemMapper orderItemMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public String createOrder(OrderCreateDTO dto) {
        // 生成订单号
        String orderNo = generateOrderNo();
        Long orderId = IdUtil.getSnowflakeNextId();

        // 计算总金额
        BigDecimal totalAmount = BigDecimal.ZERO;
        for (OrderItemDTO item : dto.getItems()) {
            totalAmount = totalAmount.add(item.getPrice().multiply(new BigDecimal(item.getQuantity())));
        }

        // 计算实付金额
        BigDecimal pointsAmount = dto.getPointsAmount() != null ? dto.getPointsAmount() : BigDecimal.ZERO;
        BigDecimal payAmount = totalAmount.subtract(pointsAmount);

        // 创建订单
        Order order = new Order();
        order.setOrderId(orderId);
        order.setOrderNo(orderNo);
        order.setUserId(dto.getUserId());
        order.setMerchantId(dto.getMerchantId());
        order.setTotalAmount(totalAmount);
        order.setPayAmount(payAmount);
        order.setDiscountAmount(BigDecimal.ZERO);
        order.setPointsAmount(pointsAmount);
        order.setFreightAmount(BigDecimal.ZERO);
        order.setOrderStatus(OrderStatus.PENDING_PAYMENT.getCode());
        order.setPayStatus(0);
        order.setReceiverName(dto.getReceiverName());
        order.setReceiverPhone(dto.getReceiverPhone());
        order.setReceiverAddress(dto.getReceiverAddress());
        order.setBuyerMessage(dto.getBuyerMessage());
        order.setIsGroupBuy(false);
        orderMapper.insert(order);

        // 创建订单明细
        for (OrderItemDTO itemDTO : dto.getItems()) {
            OrderItem item = new OrderItem();
            item.setOrderId(orderId);
            item.setProductId(itemDTO.getProductId());
            item.setSkuId(itemDTO.getSkuId());
            item.setProductName(itemDTO.getProductName());
            item.setProductImage(itemDTO.getProductImage());
            item.setSkuAttr(itemDTO.getSkuAttr());
            item.setPrice(itemDTO.getPrice());
            item.setQuantity(itemDTO.getQuantity());
            item.setTotalAmount(itemDTO.getPrice().multiply(new BigDecimal(itemDTO.getQuantity())));
            orderItemMapper.insert(item);
        }

        log.info("创建订单成功: orderNo={}", orderNo);
        return orderNo;
    }

    @Override
    public OrderVO getByOrderNo(String orderNo) {
        Order order = orderMapper.selectOne(
                new LambdaQueryWrapper<Order>().eq(Order::getOrderNo, orderNo)
        );
        return convertToVO(order);
    }

    @Override
    public OrderVO getByOrderId(Long orderId) {
        Order order = orderMapper.selectById(orderId);
        return convertToVO(order);
    }

    @Override
    public List<OrderVO> listByUserId(Long userId) {
        List<Order> orders = orderMapper.selectList(
                new LambdaQueryWrapper<Order>()
                        .eq(Order::getUserId, userId)
                        .orderByDesc(Order::getCreatedAt)
        );
        return orders.stream().map(this::convertToVO).collect(Collectors.toList());
    }

    @Override
    public List<OrderVO> listByUserIdAndStatus(Long userId, Integer status) {
        List<Order> orders = orderMapper.selectList(
                new LambdaQueryWrapper<Order>()
                        .eq(Order::getUserId, userId)
                        .eq(Order::getOrderStatus, status)
                        .orderByDesc(Order::getCreatedAt)
        );
        return orders.stream().map(this::convertToVO).collect(Collectors.toList());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean payOrder(String orderNo, String paymentMethod) {
        Order order = getOrderByNo(orderNo);
        if (!OrderStatus.PENDING_PAYMENT.getCode().equals(order.getOrderStatus())) {
            throw new BusinessException("订单状态不允许支付");
        }
        order.setOrderStatus(OrderStatus.PENDING_SHIPMENT.getCode());
        order.setPayStatus(1);
        order.setPaymentMethod(paymentMethod);
        order.setPaidAt(LocalDateTime.now());
        orderMapper.updateById(order);
        log.info("订单支付成功: orderNo={}", orderNo);
        return true;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean cancelOrder(String orderNo, String reason) {
        Order order = getOrderByNo(orderNo);
        if (!OrderStatus.PENDING_PAYMENT.getCode().equals(order.getOrderStatus())) {
            throw new BusinessException("只有待支付订单可以取消");
        }
        order.setOrderStatus(OrderStatus.CANCELLED.getCode());
        order.setCancelReason(reason);
        orderMapper.updateById(order);
        log.info("订单已取消: orderNo={}", orderNo);
        return true;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean shipOrder(String orderNo) {
        Order order = getOrderByNo(orderNo);
        if (!OrderStatus.PENDING_SHIPMENT.getCode().equals(order.getOrderStatus())) {
            throw new BusinessException("订单状态不允许发货");
        }
        order.setOrderStatus(OrderStatus.PENDING_RECEIPT.getCode());
        order.setShippedAt(LocalDateTime.now());
        orderMapper.updateById(order);
        log.info("订单已发货: orderNo={}", orderNo);
        return true;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean confirmReceipt(String orderNo) {
        Order order = getOrderByNo(orderNo);
        if (!OrderStatus.PENDING_RECEIPT.getCode().equals(order.getOrderStatus())) {
            throw new BusinessException("订单状态不允许确认收货");
        }
        order.setOrderStatus(OrderStatus.COMPLETED.getCode());
        order.setCompletedAt(LocalDateTime.now());
        orderMapper.updateById(order);
        log.info("订单已完成: orderNo={}", orderNo);
        return true;
    }

    private Order getOrderByNo(String orderNo) {
        Order order = orderMapper.selectOne(
                new LambdaQueryWrapper<Order>().eq(Order::getOrderNo, orderNo)
        );
        if (order == null) {
            throw new BusinessException("订单不存在");
        }
        return order;
    }

    private String generateOrderNo() {
        return LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"))
                + String.format("%06d", (int)(Math.random() * 1000000));
    }

    private OrderVO convertToVO(Order order) {
        if (order == null) return null;
        OrderVO vo = new OrderVO();
        BeanUtils.copyProperties(order, vo);
        OrderStatus status = OrderStatus.fromCode(order.getOrderStatus());
        if (status != null) {
            vo.setOrderStatusDesc(status.getDesc());
        }
        // 查询订单明细
        List<OrderItem> items = orderItemMapper.selectList(
                new LambdaQueryWrapper<OrderItem>().eq(OrderItem::getOrderId, order.getOrderId())
        );
        vo.setItems(items.stream().map(this::convertItemToVO).collect(Collectors.toList()));
        return vo;
    }

    private OrderItemVO convertItemToVO(OrderItem item) {
        OrderItemVO vo = new OrderItemVO();
        BeanUtils.copyProperties(item, vo);
        return vo;
    }
}

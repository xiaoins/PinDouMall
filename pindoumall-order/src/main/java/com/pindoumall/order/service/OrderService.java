package com.pindoumall.order.service;

import com.pindoumall.order.dto.OrderCreateDTO;
import com.pindoumall.order.vo.OrderVO;
import java.util.List;

public interface OrderService {
    String createOrder(OrderCreateDTO dto);
    OrderVO getByOrderNo(String orderNo);
    OrderVO getByOrderId(Long orderId);
    List<OrderVO> listByUserId(Long userId);
    List<OrderVO> listByUserIdAndStatus(Long userId, Integer status);
    boolean payOrder(String orderNo, String paymentMethod);
    boolean cancelOrder(String orderNo, String reason);
    boolean shipOrder(String orderNo);
    boolean confirmReceipt(String orderNo);
}

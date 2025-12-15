package com.pindoumall.cart.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.pindoumall.cart.dto.CartAddDTO;
import com.pindoumall.cart.entity.Cart;
import com.pindoumall.cart.mapper.CartMapper;
import com.pindoumall.cart.service.CartService;
import com.pindoumall.cart.vo.CartItemVO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class CartServiceImpl implements CartService {

    private final CartMapper cartMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long add(CartAddDTO dto) {
        // 检查是否已存在
        Cart existing = cartMapper.selectOne(
                new LambdaQueryWrapper<Cart>()
                        .eq(Cart::getUserId, dto.getUserId())
                        .eq(Cart::getProductId, dto.getProductId())
                        .eq(dto.getSkuId() != null, Cart::getSkuId, dto.getSkuId())
        );
        if (existing != null) {
            existing.setQuantity(existing.getQuantity() + dto.getQuantity());
            cartMapper.updateById(existing);
            log.info("更新购物车数量: cartId={}", existing.getCartId());
            return existing.getCartId();
        }
        
        Cart cart = new Cart();
        cart.setUserId(dto.getUserId());
        cart.setProductId(dto.getProductId());
        cart.setSkuId(dto.getSkuId());
        cart.setQuantity(dto.getQuantity());
        cart.setSelected(true);
        cartMapper.insert(cart);
        log.info("添加购物车成功: userId={}, productId={}", dto.getUserId(), dto.getProductId());
        return cart.getCartId();
    }

    @Override
    public List<CartItemVO> listByUserId(Long userId) {
        List<Cart> carts = cartMapper.selectList(
                new LambdaQueryWrapper<Cart>()
                        .eq(Cart::getUserId, userId)
                        .orderByDesc(Cart::getCreatedAt)
        );
        // TODO: 通过商品服务获取商品信息填充
        return carts.stream().map(this::convertToVO).collect(Collectors.toList());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean updateQuantity(Long cartId, Integer quantity) {
        Cart cart = cartMapper.selectById(cartId);
        if (cart == null) return false;
        cart.setQuantity(quantity);
        return cartMapper.updateById(cart) > 0;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean updateSelected(Long cartId, Boolean selected) {
        Cart cart = cartMapper.selectById(cartId);
        if (cart == null) return false;
        cart.setSelected(selected);
        return cartMapper.updateById(cart) > 0;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean selectAll(Long userId, Boolean selected) {
        return cartMapper.update(null,
                new LambdaUpdateWrapper<Cart>()
                        .eq(Cart::getUserId, userId)
                        .set(Cart::getSelected, selected)
        ) > 0;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean delete(Long cartId) {
        return cartMapper.deleteById(cartId) > 0;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deleteSelected(Long userId) {
        return cartMapper.delete(
                new LambdaQueryWrapper<Cart>()
                        .eq(Cart::getUserId, userId)
                        .eq(Cart::getSelected, true)
        ) > 0;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean clearCart(Long userId) {
        return cartMapper.delete(
                new LambdaQueryWrapper<Cart>().eq(Cart::getUserId, userId)
        ) > 0;
    }

    @Override
    public int countItems(Long userId) {
        Long count = cartMapper.selectCount(
                new LambdaQueryWrapper<Cart>().eq(Cart::getUserId, userId)
        );
        return count.intValue();
    }

    private CartItemVO convertToVO(Cart cart) {
        CartItemVO vo = new CartItemVO();
        BeanUtils.copyProperties(cart, vo);
        return vo;
    }
}

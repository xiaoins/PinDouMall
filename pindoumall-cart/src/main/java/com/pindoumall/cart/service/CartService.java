package com.pindoumall.cart.service;

import com.pindoumall.cart.dto.CartAddDTO;
import com.pindoumall.cart.vo.CartItemVO;
import java.util.List;

public interface CartService {
    Long add(CartAddDTO dto);
    List<CartItemVO> listByUserId(Long userId);
    boolean updateQuantity(Long cartId, Integer quantity);
    boolean updateSelected(Long cartId, Boolean selected);
    boolean selectAll(Long userId, Boolean selected);
    boolean delete(Long cartId);
    boolean deleteSelected(Long userId);
    boolean clearCart(Long userId);
    int countItems(Long userId);
}

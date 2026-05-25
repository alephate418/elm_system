package com.elm.service;

import com.elm.entity.Cart;

import java.util.List;

/**
 * 购物车业务逻辑接口
 */
public interface CartService {
    // 查询用户在某个商家的购物车
    List<Cart> getCartByUserIdAndBusinessId(String userId, Integer businessId);

    // 添加商品到购物车
    boolean addCart(Cart cart);

    // 更新购物车商品数量
    boolean updateCartQuantity(Integer cartId, Integer quantity);

    // 删除购物车商品
    boolean deleteCart(Integer cartId);
}
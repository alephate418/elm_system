package com.elm.service.impl;

import com.elm.entity.Cart;
import com.elm.mapper.CartMapper;
import com.elm.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CartServiceImpl implements CartService {

    @Autowired
    private CartMapper cartMapper;

    @Override
    public List<Cart> getCartByUserIdAndBusinessId(String userId, Integer businessId) {
        return cartMapper.getCartByUserIdAndBusinessId(userId, businessId);
    }

    @Override
    public boolean addCart(Cart cart) {
        // 先查询该商品是否已在购物车中
        Cart existCart = cartMapper.getCartByUserIdAndFoodId(cart.getUserId(), cart.getBusinessId(), cart.getFoodId());
        if (existCart != null) {
            // 已存在，更新数量
            int newQuantity = existCart.getQuantity() + cart.getQuantity();
            existCart.setQuantity(newQuantity);
            return cartMapper.updateCart(existCart) > 0;
        } else {
            // 不存在，新增购物车项
            return cartMapper.addCart(cart) > 0;
        }
    }

    @Override
    public boolean updateCartQuantity(Integer cartId, Integer quantity) {
        // 数量不能小于1
        if (quantity < 1) {
            return false;
        }
        Cart cart = new Cart();
        cart.setCartId(cartId);
        cart.setQuantity(quantity);
        return cartMapper.updateCart(cart) > 0;
    }

    @Override
    public boolean deleteCart(Integer cartId) {
        return cartMapper.deleteCart(cartId) > 0;
    }
}
package com.elm.service.impl;

import com.elm.entity.Cart;
import com.elm.mapper.CartMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CartServiceImplTest {

    @Mock
    private CartMapper cartMapper;

    @InjectMocks
    private CartServiceImpl cartService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetCartByUserIdAndBusinessIdSuccess() {
        // 准备测试数据
        String userId = "testUser";
        Integer businessId = 1;
        List<Cart> carts = new ArrayList<>();
        Cart cart1 = new Cart();
        cart1.setCartId(1);
        cart1.setUserId(userId);
        cart1.setBusinessId(businessId);
        cart1.setFoodId(1);
        cart1.setQuantity(2);
        carts.add(cart1);

        Cart cart2 = new Cart();
        cart2.setCartId(2);
        cart2.setUserId(userId);
        cart2.setBusinessId(businessId);
        cart2.setFoodId(2);
        cart2.setQuantity(1);
        carts.add(cart2);

        // 模拟Mapper层返回
        when(cartMapper.getCartByUserIdAndBusinessId(userId, businessId)).thenReturn(carts);

        // 执行测试
        List<Cart> result = cartService.getCartByUserIdAndBusinessId(userId, businessId);

        // 验证结果
        assertNotNull(result);
        assertEquals(2, result.size());
        verify(cartMapper, times(1)).getCartByUserIdAndBusinessId(userId, businessId);
    }

    @Test
    void testGetCartByUserIdAndBusinessIdEmpty() {
        // 准备测试数据
        String userId = "testUser";
        Integer businessId = 1;

        // 模拟Mapper层返回空列表
        when(cartMapper.getCartByUserIdAndBusinessId(userId, businessId)).thenReturn(new ArrayList<>());

        // 执行测试
        List<Cart> result = cartService.getCartByUserIdAndBusinessId(userId, businessId);

        // 验证结果
        assertNotNull(result);
        assertTrue(result.isEmpty());
        verify(cartMapper, times(1)).getCartByUserIdAndBusinessId(userId, businessId);
    }

    @Test
    void testAddCartNewItemSuccess() {
        // 准备测试数据
        Cart cart = new Cart();
        cart.setUserId("testUser");
        cart.setBusinessId(1);
        cart.setFoodId(1);
        cart.setQuantity(2);

        // 模拟Mapper层：先查询购物车项不存在，然后新增成功
        when(cartMapper.getCartByUserIdAndFoodId(cart.getUserId(), cart.getBusinessId(), cart.getFoodId())).thenReturn(null);
        when(cartMapper.addCart(cart)).thenReturn(1);

        // 执行测试
        boolean result = cartService.addCart(cart);

        // 验证结果
        assertTrue(result);
        verify(cartMapper, times(1)).getCartByUserIdAndFoodId(cart.getUserId(), cart.getBusinessId(), cart.getFoodId());
        verify(cartMapper, times(1)).addCart(cart);
        verify(cartMapper, never()).updateCart(any(Cart.class)); // 新增操作，所以updateCart方法不应被调用
    }

    @Test
    void testAddCartExistingItemSuccess() {
        // 准备测试数据
        Cart cart = new Cart();
        cart.setUserId("testUser");
        cart.setBusinessId(1);
        cart.setFoodId(1);
        cart.setQuantity(2);

        Cart existCart = new Cart();
        existCart.setCartId(1);
        existCart.setUserId("testUser");
        existCart.setBusinessId(1);
        existCart.setFoodId(1);
        existCart.setQuantity(3);

        // 模拟Mapper层：先查询购物车项存在，然后更新成功
        when(cartMapper.getCartByUserIdAndFoodId(cart.getUserId(), cart.getBusinessId(), cart.getFoodId())).thenReturn(existCart);
        when(cartMapper.updateCart(existCart)).thenReturn(1);

        // 执行测试
        boolean result = cartService.addCart(cart);

        // 验证结果
        assertTrue(result);
        assertEquals(5, existCart.getQuantity()); // 原数量3 + 新数量2 = 5
        verify(cartMapper, times(1)).getCartByUserIdAndFoodId(cart.getUserId(), cart.getBusinessId(), cart.getFoodId());
        verify(cartMapper, times(1)).updateCart(existCart);
        verify(cartMapper, never()).addCart(any(Cart.class)); // 更新操作，所以addCart方法不应被调用
    }

    @Test
    void testAddCartFailure() {
        // 准备测试数据
        Cart cart = new Cart();
        cart.setUserId("testUser");
        cart.setBusinessId(1);
        cart.setFoodId(1);
        cart.setQuantity(2);

        // 模拟Mapper层：查询购物车项不存在，新增失败
        when(cartMapper.getCartByUserIdAndFoodId(cart.getUserId(), cart.getBusinessId(), cart.getFoodId())).thenReturn(null);
        when(cartMapper.addCart(cart)).thenReturn(0);

        // 执行测试
        boolean result = cartService.addCart(cart);

        // 验证结果
        assertFalse(result);
        verify(cartMapper, times(1)).addCart(cart);
    }

    @Test
    void testUpdateCartQuantitySuccess() {
        // 准备测试数据
        Integer cartId = 1;
        Integer quantity = 5;

        // 模拟Mapper层返回
        when(cartMapper.updateCart(any(Cart.class))).thenReturn(1);

        // 执行测试
        boolean result = cartService.updateCartQuantity(cartId, quantity);

        // 验证结果
        assertTrue(result);
        verify(cartMapper, times(1)).updateCart(any(Cart.class));
    }

    @Test
    void testUpdateCartQuantityWithInvalidQuantity() {
        // 准备测试数据
        Integer cartId = 1;
        Integer quantity = 0; // 无效数量（小于1）

        // 执行测试
        boolean result = cartService.updateCartQuantity(cartId, quantity);

        // 验证结果
        assertFalse(result);
        verify(cartMapper, never()).updateCart(any(Cart.class)); // 无效数量，所以updateCart方法不应被调用
    }

    @Test
    void testUpdateCartQuantityFailure() {
        // 准备测试数据
        Integer cartId = 1;
        Integer quantity = 5;

        // 模拟Mapper层返回0（更新失败）
        when(cartMapper.updateCart(any(Cart.class))).thenReturn(0);

        // 执行测试
        boolean result = cartService.updateCartQuantity(cartId, quantity);

        // 验证结果
        assertFalse(result);
        verify(cartMapper, times(1)).updateCart(any(Cart.class));
    }

    @Test
    void testDeleteCartSuccess() {
        // 准备测试数据
        Integer cartId = 1;

        // 模拟Mapper层返回
        when(cartMapper.deleteCart(cartId)).thenReturn(1);

        // 执行测试
        boolean result = cartService.deleteCart(cartId);

        // 验证结果
        assertTrue(result);
        verify(cartMapper, times(1)).deleteCart(cartId);
    }

    @Test
    void testDeleteCartFailure() {
        // 准备测试数据
        Integer cartId = 1;

        // 模拟Mapper层返回0（删除失败）
        when(cartMapper.deleteCart(cartId)).thenReturn(0);

        // 执行测试
        boolean result = cartService.deleteCart(cartId);

        // 验证结果
        assertFalse(result);
        verify(cartMapper, times(1)).deleteCart(cartId);
    }
}

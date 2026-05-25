package com.elm.controller;

import com.elm.entity.Cart;
import com.elm.service.CartService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.ArrayList;
import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class CartControllerTest {

    private MockMvc mockMvc;
    private ObjectMapper objectMapper;

    @Mock
    private CartService cartService;

    @InjectMocks
    private CartController cartController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(cartController).build();
        objectMapper = new ObjectMapper();
    }

    @Test
    void testGetCartList() throws Exception {
        // 准备测试数据
        String userId = "testUser";
        Integer businessId = 1;
        List<Cart> cartList = new ArrayList<>();
        Cart cart = new Cart();
        cart.setCartId(1);
        cart.setUserId(userId);
        cart.setBusinessId(businessId);
        cart.setFoodId(1);
        cart.setQuantity(2);
        cartList.add(cart);

        // 模拟服务层返回
        when(cartService.getCartByUserIdAndBusinessId(userId, businessId)).thenReturn(cartList);

        // 执行测试
        mockMvc.perform(get("/api/cart/list")
                .param("userId", userId)
                .param("businessId", String.valueOf(businessId)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.msg").value("操作成功"))
                .andExpect(jsonPath("$.data[0].cartId").value(1))
                .andExpect(jsonPath("$.data[0].quantity").value(2));

        // 验证服务层方法被调用
        verify(cartService, times(1)).getCartByUserIdAndBusinessId(userId, businessId);
    }

    @Test
    void testAddCartSuccess() throws Exception {
        // 准备测试数据
        Cart cart = new Cart();
        cart.setUserId("testUser");
        cart.setBusinessId(1);
        cart.setFoodId(1);
        cart.setQuantity(2);

        // 模拟服务层返回
        when(cartService.addCart(cart)).thenReturn(true);

        // 执行测试
        mockMvc.perform(post("/api/cart/add")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(cart)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.msg").value("操作成功"))
                .andExpect(jsonPath("$.data").value("添加购物车成功"));

        // 验证服务层方法被调用
        verify(cartService, times(1)).addCart(cart);
    }

    @Test
    void testAddCartWithInvalidParams() throws Exception {
        // 准备测试数据：参数不完整
        Cart cart = new Cart();
        cart.setUserId("testUser");
        // 缺少businessId、foodId和quantity

        // 执行测试
        mockMvc.perform(post("/api/cart/add")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(cart)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(400))
                .andExpect(jsonPath("$.msg").value("参数错误"));
    }

    @Test
    void testAddCartWithInvalidQuantity() throws Exception {
        // 准备测试数据：数量小于1
        Cart cart = new Cart();
        cart.setUserId("testUser");
        cart.setBusinessId(1);
        cart.setFoodId(1);
        cart.setQuantity(0); // 无效数量

        // 执行测试
        mockMvc.perform(post("/api/cart/add")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(cart)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(400))
                .andExpect(jsonPath("$.msg").value("参数错误"));
    }

    @Test
    void testAddCartFailure() throws Exception {
        // 准备测试数据
        Cart cart = new Cart();
        cart.setUserId("testUser");
        cart.setBusinessId(1);
        cart.setFoodId(1);
        cart.setQuantity(2);

        // 模拟服务层返回失败
        when(cartService.addCart(cart)).thenReturn(false);

        // 执行测试
        mockMvc.perform(post("/api/cart/add")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(cart)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(500))
                .andExpect(jsonPath("$.msg").value("添加购物车失败"));
    }

    @Test
    void testUpdateCartQuantitySuccess() throws Exception {
        // 准备测试数据
        Integer cartId = 1;
        Integer quantity = 5;

        // 模拟服务层返回
        when(cartService.updateCartQuantity(cartId, quantity)).thenReturn(true);

        // 执行测试
        mockMvc.perform(post("/api/cart/update")
                .param("cartId", String.valueOf(cartId))
                .param("quantity", String.valueOf(quantity)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.msg").value("操作成功"))
                .andExpect(jsonPath("$.data").value("更新成功"));

        // 验证服务层方法被调用
        verify(cartService, times(1)).updateCartQuantity(cartId, quantity);
    }

    @Test
    void testUpdateCartQuantityWithInvalidParams() throws Exception {
        // 执行测试：缺少参数
        mockMvc.perform(post("/api/cart/update")
                .param("cartId", "1")
                // 缺少quantity参数
                )
                .andExpect(status().isBadRequest());
    }

    @Test
    void testUpdateCartQuantityWithInvalidQuantity() throws Exception {
        // 执行测试：数量小于1
        mockMvc.perform(post("/api/cart/update")
                .param("cartId", "1")
                .param("quantity", "0"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(400))
                .andExpect(jsonPath("$.msg").value("参数错误"));
    }

    @Test
    void testUpdateCartQuantityFailure() throws Exception {
        // 准备测试数据
        Integer cartId = 1;
        Integer quantity = 5;

        // 模拟服务层返回失败
        when(cartService.updateCartQuantity(cartId, quantity)).thenReturn(false);

        // 执行测试
        mockMvc.perform(post("/api/cart/update")
                .param("cartId", String.valueOf(cartId))
                .param("quantity", String.valueOf(quantity)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(500))
                .andExpect(jsonPath("$.msg").value("更新失败"));
    }

    @Test
    void testDeleteCartSuccess() throws Exception {
        // 准备测试数据
        Integer cartId = 1;

        // 模拟服务层返回
        when(cartService.deleteCart(cartId)).thenReturn(true);

        // 执行测试
        mockMvc.perform(get("/api/cart/delete/{cartId}", cartId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.msg").value("操作成功"))
                .andExpect(jsonPath("$.data").value("删除成功"));

        // 验证服务层方法被调用
        verify(cartService, times(1)).deleteCart(cartId);
    }

    @Test
    void testDeleteCartFailure() throws Exception {
        // 准备测试数据
        Integer cartId = 1;

        // 模拟服务层返回失败
        when(cartService.deleteCart(cartId)).thenReturn(false);

        // 执行测试
        mockMvc.perform(get("/api/cart/delete/{cartId}", cartId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(500))
                .andExpect(jsonPath("$.msg").value("删除失败"));
    }
}

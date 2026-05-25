package com.elm.controller;

import com.elm.entity.Orders;
import com.elm.entity.OrderDetail;
import com.elm.service.OrderService;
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

class OrderControllerTest {

    private MockMvc mockMvc;
    private ObjectMapper objectMapper;

    @Mock
    private OrderService orderService;

    @InjectMocks
    private OrderController orderController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(orderController).build();
        objectMapper = new ObjectMapper();
    }

    @Test
    void testCreateOrderSuccess() throws Exception {
        // 准备测试数据
        OrderController.OrderVO orderVO = new OrderController.OrderVO();
        Orders order = new Orders();
        order.setUserId("testUser");
        order.setBusinessId(1);
        order.setOrderTotal(50.0);
        orderVO.setOrder(order);

        List<OrderDetail> orderDetailList = new ArrayList<>();
        OrderDetail orderDetail = new OrderDetail();
        orderDetail.setFoodId(1);
        orderDetail.setQuantity(2);
        orderDetail.setFoodPrice(25.0);
        orderDetailList.add(orderDetail);
        orderVO.setOrderDetailList(orderDetailList);

        String orderId = "202512230001";

        // 模拟服务层返回
        when(orderService.createOrder(order, orderDetailList)).thenReturn(orderId);

        // 执行测试
        mockMvc.perform(post("/api/order/create")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(orderVO)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.msg").value("操作成功"))
                .andExpect(jsonPath("$.data").value(orderId));

        // 验证服务层方法被调用
        verify(orderService, times(1)).createOrder(order, orderDetailList);
    }

    @Test
    void testCreateOrderWithInvalidParams() throws Exception {
        // 准备测试数据：参数不完整
        OrderController.OrderVO orderVO = new OrderController.OrderVO();
        // 只设置订单，不设置订单明细
        Orders order = new Orders();
        order.setUserId("testUser");
        orderVO.setOrder(order);
        orderVO.setOrderDetailList(null); // 订单明细为null

        // 执行测试
        mockMvc.perform(post("/api/order/create")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(orderVO)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(400))
                .andExpect(jsonPath("$.msg").value("参数错误"));
    }

    @Test
    void testCreateOrderFailure() throws Exception {
        // 准备测试数据
        OrderController.OrderVO orderVO = new OrderController.OrderVO();
        Orders order = new Orders();
        order.setUserId("testUser");
        order.setBusinessId(1);
        orderVO.setOrder(order);

        List<OrderDetail> orderDetailList = new ArrayList<>();
        OrderDetail orderDetail = new OrderDetail();
        orderDetail.setFoodId(1);
        orderDetail.setQuantity(2);
        orderDetailList.add(orderDetail);
        orderVO.setOrderDetailList(orderDetailList);

        // 模拟服务层抛出异常
        when(orderService.createOrder(order, orderDetailList)).thenThrow(new RuntimeException("创建订单失败"));

        // 执行测试
        mockMvc.perform(post("/api/order/create")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(orderVO)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(500))
                .andExpect(jsonPath("$.msg").value("创建订单失败：创建订单失败"));
    }

    @Test
    void testGetOrderList() throws Exception {
        // 准备测试数据
        String userId = "testUser";
        List<Orders> orderList = new ArrayList<>();
        Orders order = new Orders();
        order.setOrderId("202512230001");
        order.setUserId(userId);
        order.setBusinessId(1);
        order.setOrderTotal(50.0);
        orderList.add(order);

        // 模拟服务层返回
        when(orderService.getOrderByUserId(userId)).thenReturn(orderList);

        // 执行测试
        mockMvc.perform(get("/api/order/list/{userId}", userId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.msg").value("操作成功"))
                .andExpect(jsonPath("$.data[0].orderId").value("202512230001"))
                .andExpect(jsonPath("$.data[0].orderTotal").value(50.0));

        // 验证服务层方法被调用
        verify(orderService, times(1)).getOrderByUserId(userId);
    }

    @Test
    void testGetOrderByIdSuccess() throws Exception {
        // 准备测试数据
        String orderId = "202512230001";
        Orders order = new Orders();
        order.setOrderId(orderId);
        order.setUserId("testUser");
        order.setBusinessId(1);

        // 模拟服务层返回
        when(orderService.getOrderById(orderId)).thenReturn(order);

        // 执行测试
        mockMvc.perform(get("/api/order/{orderId}", orderId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.msg").value("操作成功"))
                .andExpect(jsonPath("$.data.orderId").value(orderId));

        // 验证服务层方法被调用
        verify(orderService, times(1)).getOrderById(orderId);
    }

    @Test
    void testGetOrderByIdNotFound() throws Exception {
        // 准备测试数据
        String orderId = "202512239999";

        // 模拟服务层返回null（订单不存在）
        when(orderService.getOrderById(orderId)).thenReturn(null);

        // 执行测试
        mockMvc.perform(get("/api/order/{orderId}", orderId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(500))
                .andExpect(jsonPath("$.msg").value("订单不存在"));
    }

    @Test
    void testPayOrderSuccess() throws Exception {
        // 准备测试数据
        String orderId = "202512230001";

        // 模拟服务层返回
        when(orderService.payOrder(orderId)).thenReturn(true);

        // 执行测试
        mockMvc.perform(post("/api/order/pay/{orderId}", orderId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.msg").value("操作成功"))
                .andExpect(jsonPath("$.data").value("支付成功"));

        // 验证服务层方法被调用
        verify(orderService, times(1)).payOrder(orderId);
    }

    @Test
    void testPayOrderFailure() throws Exception {
        // 准备测试数据
        String orderId = "202512230001";

        // 模拟服务层返回失败
        when(orderService.payOrder(orderId)).thenReturn(false);

        // 执行测试
        mockMvc.perform(post("/api/order/pay/{orderId}", orderId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(500))
                .andExpect(jsonPath("$.msg").value("支付失败"));
    }
}

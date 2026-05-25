package com.elm.service;

import com.elm.entity.Orders;
import com.elm.entity.OrderDetail;

import java.util.List;

/**
 * 订单业务逻辑接口
 */
public interface OrderService {
    // 创建订单（包含订单明细）
    String createOrder(Orders order, List<OrderDetail> orderDetailList);

    // 查询用户订单列表
    List<Orders> getOrderByUserId(String userId);

    // 查询订单详情（包含订单明细）
    Orders getOrderById(String orderId);

    // 支付订单（更新订单状态）
    boolean payOrder(String orderId);
}
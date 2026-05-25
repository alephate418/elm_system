package com.elm.service.impl;

import com.elm.entity.Orders;
import com.elm.entity.OrderDetail;
import com.elm.mapper.OrderMapper;
import com.elm.mapper.OrderDetailMapper;
import com.elm.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderMapper orderMapper;

    @Autowired
    private OrderDetailMapper orderDetailMapper;

    @Override
    @Transactional
    public String createOrder(Orders order, List<OrderDetail> orderDetailList) {
        // 1. 新增订单
        int orderRows = orderMapper.addOrder(order);
        if (orderRows <= 0) {
            throw new RuntimeException("创建订单失败");
        }

        // 2. 批量新增订单明细（设置订单ID）
        for (OrderDetail detail : orderDetailList) {
            detail.setOrderId(order.getOrderId());
        }

        // 3. 返回订单ID
        return order.getOrderId();
    }

    @Override
    public List<Orders> getOrderByUserId(String userId) {
        return orderMapper.getOrderByUserId(userId);
    }

    @Override
    public Orders getOrderById(String orderId) {
        return orderMapper.getOrderById(orderId);
    }

    @Override
    public boolean payOrder(String orderId) {
        // 将订单状态更新为已支付
        return orderMapper.updateOrderStatus(orderId, 1) > 0;
    }


}
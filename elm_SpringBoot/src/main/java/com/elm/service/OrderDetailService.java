package com.elm.service;

import com.elm.entity.OrderDetail;

import java.util.List;

/**
 * 订单明细业务逻辑接口
 */
public interface OrderDetailService {
    // 批量添加订单明细
    boolean batchAddOrderDetail(List<OrderDetail> orderDetailList);
    
    // 根据订单ID查询订单明细
    List<OrderDetail> getByOrderId(String orderId);
}
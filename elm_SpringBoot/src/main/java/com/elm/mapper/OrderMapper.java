package com.elm.mapper;

import com.elm.entity.Orders;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 订单数据访问接口
 */
@Mapper
public interface OrderMapper {
    // 新增订单
    int addOrder(Orders order);

    // 根据用户ID查询订单列表
    List<Orders> getOrderByUserId(@Param("userId") String userId);

    // 根据订单ID查询订单详情
    Orders getOrderById(@Param("orderId") String orderId);

    // 更新订单状态（支付状态）
    int updateOrderStatus(@Param("orderId") String orderId, @Param("status") Integer status);
}
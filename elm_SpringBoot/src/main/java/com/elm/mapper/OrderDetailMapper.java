package com.elm.mapper;

import com.elm.entity.OrderDetail;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 订单明细数据访问接口
 */
@Mapper
public interface OrderDetailMapper {


    // 根据订单ID查询订单明细
    List<OrderDetail> getOrderDetailByOrderId(@Param("orderId") String orderId);
}
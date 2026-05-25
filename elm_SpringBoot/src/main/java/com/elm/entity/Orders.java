package com.elm.entity;

import lombok.Data;

@Data
public class Orders {
    private String orderId;      // 订单编号（主键）
    private String userId;       // 用户编号
    private Integer businessId;  // 商家编号
    private String daId;         // 配送地址编号
    private Double orderTotal;   // 订单总金额
    private Integer orderState;  // 订单状态（1：待付款，2：待接单，3：待配送，4：已完成，5：已取消）
    private String orderDate;    // 下单时间
    private String deliveryTime; // 预计送达时间
    private String takeTime;     // 接单时间
    private String finishTime;   // 完成时间
    private String cancelReason; // 取消原因
    private Integer delTag;      // 删除标记（1：正常，0：删除）
}
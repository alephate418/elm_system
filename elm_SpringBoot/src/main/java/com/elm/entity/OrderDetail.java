package com.elm.entity;

import lombok.Data;

@Data
public class OrderDetail {
    private Integer odId;        // 订单详情编号（主键）
    private String orderId;      // 订单编号
    private Integer foodId;      // 食品编号
    private Integer quantity;    // 数量
    private Double foodPrice;    // 食品价格
    private Integer delTag;      // 删除标记（1：正常，0：删除）
}
package com.elm.entity;

import lombok.Data;

@Data
public class Cart {
    private Integer cartId;     // 购物车编号（主键）
    private String userId;      // 用户编号
    private Integer businessId; // 商家编号
    private Integer foodId;     // 食品编号
    private Integer quantity;   // 数量
    private Integer delTag;     // 删除标记（1：正常，0：删除）
}
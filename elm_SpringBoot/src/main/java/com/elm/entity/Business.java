package com.elm.entity;

import lombok.Data;

@Data
public class Business {
    private Integer businessId;      // 商家编号（主键）
    private String businessName;     // 商家名称
    private String businessAddress;  // 商家地址
    private String businessExplain;  // 商家介绍
    private String businessImg;      // 商家图片（URL）
    private Integer orderTypeId;     // 所属分类ID
    private Double starPrice;        // 起送价格
    private Double deliveryPrice;    // 配送费
    private Integer orderNum;        // 订单数量
    private Integer businessStatus;  // 商家状态（1：营业，0：休息）
    private Integer delTag;          // 删除标记（1：正常，0：删除）
}
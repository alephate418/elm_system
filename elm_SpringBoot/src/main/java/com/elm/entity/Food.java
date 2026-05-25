package com.elm.entity;

import lombok.Data;

@Data
public class Food {
    private Integer foodId;      // 食品编号（主键）
    private Integer businessId;  // 所属商家编号
    private String foodName;     // 食品名称
    private Double foodPrice;    // 食品价格
    private String foodExplain;  // 食品介绍
    private String foodImg;      // 食品图片（URL）
    private Integer foodFavor;   // 是否为热销食品（1：是，0：否）
    private Integer delTag;      // 删除标记（1：正常，0：删除）
}
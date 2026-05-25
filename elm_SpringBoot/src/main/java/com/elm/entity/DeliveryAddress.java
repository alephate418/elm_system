package com.elm.entity;

import lombok.Data;

@Data
public class DeliveryAddress {
    private Integer daId;
    private String userId;        // 用户编号
    private String contactName;   // 联系人
    private String contactSex;    // 联系人性别（男/女）
    private String contactTel;    // 联系人电话
    private String address;       // 配送地址
    private Integer isDefault;    // 是否默认地址（1：是，0：否）
    private Integer delTag;       // 删除标记（1：正常，0：删除）
}
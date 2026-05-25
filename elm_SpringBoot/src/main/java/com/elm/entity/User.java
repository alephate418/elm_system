package com.elm.entity;

import lombok.Data;

@Data
public class User {
    private String userId;     // 用户编号
    private String password;   // 密码
    private String userName;   // 用户名
    private Integer userSex;   // 用户性别
    private String userImg;    // 用户头像
    private Integer delTag;    // 删除标记（1：正常，0：删除）
}
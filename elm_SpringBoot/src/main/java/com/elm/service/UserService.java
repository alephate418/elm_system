package com.elm.service;

import com.elm.entity.User;

/**
 * 用户业务逻辑接口：定义用户相关的业务方法
 */
public interface UserService {
    // 登录
    User login(User user);

    // 注册
    boolean register(User user);

    // 根据用户ID查询用户
    User getUserById(String userId);
}
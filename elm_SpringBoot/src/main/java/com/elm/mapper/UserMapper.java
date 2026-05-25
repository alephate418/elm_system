package com.elm.mapper;

import com.elm.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;


public interface UserMapper {
    // 根据用户名和密码查询用户（登录用）
//    User login(@Param("userId") String userId, @Param("password") String password);
    User login(User user);

    // 新增用户
    int register(User user);

    // 根据用户ID查询用户信息
    User getUserById(String userId);
}
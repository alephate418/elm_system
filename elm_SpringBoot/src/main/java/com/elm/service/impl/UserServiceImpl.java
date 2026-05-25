package com.elm.service.impl;

import com.elm.entity.User;
import com.elm.mapper.UserMapper;
import com.elm.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 用户业务逻辑实现类：实现具体的业务逻辑
 */
@Service  // 标记为服务组件，交给Spring容器管理
public class UserServiceImpl implements UserService {
    // 自动注入UserMapper
    @Autowired
    private UserMapper userMapper;

    /**
     * 登录业务：验证用户名和密码
     * @return 登录成功返回用户信息，失败返回null
     */
    @Override
//    public User login(String userId, String password) {
    public User login(User user) {
        // 调用Mapper查询数据库
        return userMapper.login(user);
    }

    /**
     * 注册业务：新增用户
     * @param user 用户信息
     * @return 注册成功返回true，失败返回false
     */
    @Override
    public boolean register(User user) {
        // 先查询用户是否已存在
        User existUser = userMapper.getUserById(user.getUserId());
        if (existUser != null) {
            // 用户已存在，注册失败
            return false;
        }
        int rows = userMapper.register(user);
        return rows > 0;
    }


    @Override
    public User getUserById(String userId) {
        return userMapper.getUserById(userId);
    }
}
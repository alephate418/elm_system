package com.elm.controller;

import com.elm.entity.User;
import com.elm.service.UserService;
import com.elm.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 用户控制器：处理用户相关的HTTP请求（登录、注册等）
 */
@RestController  // 标记为REST风格控制器，返回JSON数据
@RequestMapping("/api/user")  // 接口前缀：所有接口都以/api/user开头
@CrossOrigin  // 允许跨域（前后端分离必加）
public class UserController {

    @Autowired
    private UserService userService;

    /**
     * 登录接口：POST请求
     * @return 统一返回结果
     */
    @PostMapping("/login")
    public Result login(@RequestBody User user) {
//    public Result login(@RequestParam String userId, @RequestParam String password) {
        // 验证参数
        String userId = user.getUserId();
        String password = user.getPassword();
        if (userId== null || userId.trim().isEmpty() || password == null || password.trim().isEmpty()) {
            return Result.paramError("用户名或密码不能为空");
        }

        // 调用服务层登录方法
        User dbUser = userService.login(user);
        if (dbUser != null) {
            // 登录成功
            return Result.success(dbUser);
        } else {
            // 登录失败
            return Result.error("用户名或密码错误");
        }
    }

    /**
     * 注册接口：POST请求
     * @param user 用户信息
     * @return 统一返回结果
     */
    @PostMapping("/register")
    public Result register(@RequestBody User user) {
        // 验证参数
        if (user.getUserId() == null || user.getUserId().trim().isEmpty() ||
                user.getPassword() == null || user.getPassword().trim().isEmpty() ||
                user.getUserName() == null || user.getUserName().trim().isEmpty()) {
            return Result.paramError("用户名、密码、昵称不能为空");
        }

        // 调用服务层注册方法
        boolean success = userService.register(user);
        if (success) {
            return Result.success("注册成功");
        } else {
            return Result.error("用户名已存在");
        }
    }

    /**
     * 根据用户ID查询用户信息：GET请求
     * @param userId 用户ID
     * @return 统一返回结果
     */
    @GetMapping("/{userId}")
    public Result getUserById(@PathVariable String userId) {
        User user = userService.getUserById(userId);
        if (user != null) {
            return Result.success(user);
        } else {
            return Result.error("用户不存在");
        }
    }
}
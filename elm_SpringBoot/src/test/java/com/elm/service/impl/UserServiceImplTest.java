package com.elm.service.impl;

import com.elm.entity.User;
import com.elm.mapper.UserMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UserServiceImplTest {

    @Mock
    private UserMapper userMapper;

    @InjectMocks
    private UserServiceImpl userService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testLoginSuccess() {
        // 准备测试数据
        String userId = "testUser";
        String password = "testPass";
        User user = new User();
        user.setUserId(userId);
        user.setPassword(password);
        user.setUserName("测试用户");

        // 模拟Mapper层返回
        when(userMapper.login(user)).thenReturn(user);

        // 执行测试
        User result = userService.login(user);

        // 验证结果
        assertNotNull(result);
        assertEquals(userId, result.getUserId());
        verify(userMapper, times(1)).login(user);
    }

    @Test
    void testLoginFailure() {
        // 准备测试数据
        String userId = "testUser";
        String password = "wrongPass";
        User user = new User();
        user.setUserId(userId);
        user.setPassword(password);
        // 模拟Mapper层返回null（登录失败）
        when(userMapper.login(user)).thenReturn(null);

        // 执行测试
        User result = userService.login(user);

        // 验证结果
        assertNull(result);
        verify(userMapper, times(1)).login(user);
    }

    @Test
    void testRegisterSuccess() {
        // 准备测试数据
        User user = new User();
        user.setUserId("newUser");
        user.setPassword("newPass");
        user.setUserName("新用户");

        // 模拟Mapper层：先查询用户不存在，然后注册成功
        when(userMapper.getUserById(user.getUserId())).thenReturn(null);
        when(userMapper.register(user)).thenReturn(1);

        // 执行测试
        boolean result = userService.register(user);

        // 验证结果
        assertTrue(result);
        verify(userMapper, times(1)).getUserById(user.getUserId());
        verify(userMapper, times(1)).register(user);
    }

    @Test
    void testRegisterFailure_UserExists() {
        // 准备测试数据
        User user = new User();
        user.setUserId("existingUser");
        user.setPassword("pass");
        user.setUserName("已有用户");

        // 模拟Mapper层：查询到用户已存在
        when(userMapper.getUserById(user.getUserId())).thenReturn(user);

        // 执行测试
        boolean result = userService.register(user);

        // 验证结果
        assertFalse(result);
        verify(userMapper, times(1)).getUserById(user.getUserId());
        verify(userMapper, never()).register(any(User.class)); // 验证register方法从未被调用
    }

    @Test
    void testRegisterFailure_DatabaseError() {
        // 准备测试数据
        User user = new User();
        user.setUserId("newUser");
        user.setPassword("newPass");
        user.setUserName("新用户");

        // 模拟Mapper层：查询用户不存在，但注册失败（影响行数为0）
        when(userMapper.getUserById(user.getUserId())).thenReturn(null);
        when(userMapper.register(user)).thenReturn(0);

        // 执行测试
        boolean result = userService.register(user);

        // 验证结果
        assertFalse(result);
        verify(userMapper, times(1)).getUserById(user.getUserId());
        verify(userMapper, times(1)).register(user);
    }

    @Test
    void testGetUserByIdSuccess() {
        // 准备测试数据
        String userId = "testUser";
        User user = new User();
        user.setUserId(userId);
        user.setUserName("测试用户");

        // 模拟Mapper层返回
        when(userMapper.getUserById(userId)).thenReturn(user);

        // 执行测试
        User result = userService.getUserById(userId);

        // 验证结果
        assertNotNull(result);
        assertEquals(userId, result.getUserId());
        verify(userMapper, times(1)).getUserById(userId);
    }

    @Test
    void testGetUserByIdNotFound() {
        // 准备测试数据
        String userId = "nonExistentUser";

        // 模拟Mapper层返回null（用户不存在）
        when(userMapper.getUserById(userId)).thenReturn(null);

        // 执行测试
        User result = userService.getUserById(userId);

        // 验证结果
        assertNull(result);
        verify(userMapper, times(1)).getUserById(userId);
    }
}

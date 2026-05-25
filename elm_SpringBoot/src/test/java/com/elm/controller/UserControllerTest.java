package com.elm.controller;

import com.elm.entity.User;
import com.elm.service.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import com.fasterxml.jackson.databind.ObjectMapper;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class UserControllerTest {

    private MockMvc mockMvc;
    private ObjectMapper objectMapper;

    @Mock
    private UserService userService;

    @InjectMocks
    private UserController userController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(userController).build();
        objectMapper = new ObjectMapper();
    }

    @Test
    void testLoginSuccess() throws Exception {
        // 准备测试数据
        String userId = "testUser";
        String password = "testPass";
        User user = new User();
        user.setUserId(userId);
        user.setPassword(password);
        user.setUserName("测试用户");

        // 模拟服务层返回
        when(userService.login(user)).thenReturn(user);

        // 执行测试
        mockMvc.perform(post("/api/user/login")
                .param("userId", userId)
                .param("password", password)
                .contentType(MediaType.APPLICATION_FORM_URLENCODED))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.msg").value("操作成功"))
                .andExpect(jsonPath("$.data.userId").value(userId));

        // 验证服务层方法被调用
        verify(userService, times(1)).login(user);
    }

    @Test
    void testLoginFailure() throws Exception {
        // 准备测试数据
        String userId = "testUser";
        String password = "wrongPass";
        User user = new User();
        user.setUserId(userId);
        user.setPassword(password);
        // 模拟服务层返回null（登录失败）
        when(userService.login(user)).thenReturn(null);

        // 执行测试
        mockMvc.perform(post("/api/user/login")
                .param("userId", userId)
                .param("password", password)
                .contentType(MediaType.APPLICATION_FORM_URLENCODED))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(500))
                .andExpect(jsonPath("$.msg").value("用户名或密码错误"));
    }

    @Test
    void testLoginWithEmptyParams() throws Exception {
        // 执行测试：空用户名和密码
        mockMvc.perform(post("/api/user/login")
                .param("userId", "")
                .param("password", "")
                .contentType(MediaType.APPLICATION_FORM_URLENCODED))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(400))
                .andExpect(jsonPath("$.msg").value("用户名或密码不能为空"));
    }

    @Test
    void testRegisterSuccess() throws Exception {
        // 准备测试数据
        User user = new User();
        user.setUserId("newUser");
        user.setPassword("newPass");
        user.setUserName("新用户");

        // 模拟服务层返回注册成功
        when(userService.register(user)).thenReturn(true);

        // 执行测试
        mockMvc.perform(post("/api/user/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(user)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.msg").value("操作成功"))
                .andExpect(jsonPath("$.data").value("注册成功"));

        // 验证服务层方法被调用
        verify(userService, times(1)).register(user);
    }

    @Test
    void testRegisterFailure() throws Exception {
        // 准备测试数据
        User user = new User();
        user.setUserId("existingUser");
        user.setPassword("pass");
        user.setUserName("已有用户");

        // 模拟服务层返回注册失败（用户名已存在）
        when(userService.register(user)).thenReturn(false);

        // 执行测试
        mockMvc.perform(post("/api/user/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(user)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(500))
                .andExpect(jsonPath("$.msg").value("用户名已存在"));
    }

    @Test
    void testGetUserByIdSuccess() throws Exception {
        // 准备测试数据
        String userId = "testUser";
        User user = new User();
        user.setUserId(userId);
        user.setUserName("测试用户");

        // 模拟服务层返回
        when(userService.getUserById(userId)).thenReturn(user);

        // 执行测试
        mockMvc.perform(get("/api/user/{userId}", userId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.msg").value("操作成功"))
                .andExpect(jsonPath("$.data.userId").value(userId));

        // 验证服务层方法被调用
        verify(userService, times(1)).getUserById(userId);
    }

    @Test
    void testGetUserByIdNotFound() throws Exception {
        // 准备测试数据
        String userId = "nonExistentUser";

        // 模拟服务层返回null（用户不存在）
        when(userService.getUserById(userId)).thenReturn(null);

        // 执行测试
        mockMvc.perform(get("/api/user/{userId}", userId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(500))
                .andExpect(jsonPath("$.msg").value("用户不存在"));
    }
}
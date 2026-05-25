package com.elm.controller;

import com.elm.entity.Food;
import com.elm.service.FoodService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.ArrayList;
import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class FoodControllerTest {

    private MockMvc mockMvc;

    @Mock
    private FoodService foodService;

    @InjectMocks
    private FoodController foodController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(foodController).build();
    }

    @Test
    void testGetFoodByBusinessId() throws Exception {
        // 准备测试数据
        Integer businessId = 1;
        List<Food> foodList = new ArrayList<>();
        Food food = new Food();
        food.setFoodId(1);
        food.setBusinessId(businessId);
        food.setFoodName("测试食品");
        food.setFoodExplain("测试食品说明");
        food.setFoodPrice(10.5);
        foodList.add(food);

        // 模拟服务层返回
        when(foodService.getFoodByBusinessId(businessId)).thenReturn(foodList);

        // 执行测试
        mockMvc.perform(get("/api/food/list/{businessId}", businessId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.msg").value("操作成功"))
                .andExpect(jsonPath("$.data[0].foodId").value(1))
                .andExpect(jsonPath("$.data[0].foodName").value("测试食品"))
                .andExpect(jsonPath("$.data[0].foodPrice").value(10.5));

        // 验证服务层方法被调用
        verify(foodService, times(1)).getFoodByBusinessId(businessId);
    }

    @Test
    void testGetFoodByIdSuccess() throws Exception {
        // 准备测试数据
        Integer foodId = 1;
        Food food = new Food();
        food.setFoodId(foodId);
        food.setBusinessId(1);
        food.setFoodName("测试食品");
        food.setFoodExplain("测试食品说明");
        food.setFoodPrice(10.5);

        // 模拟服务层返回
        when(foodService.getFoodById(foodId)).thenReturn(food);

        // 执行测试
        mockMvc.perform(get("/api/food/{foodId}", foodId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.msg").value("操作成功"))
                .andExpect(jsonPath("$.data.foodId").value(foodId))
                .andExpect(jsonPath("$.data.foodName").value("测试食品"));

        // 验证服务层方法被调用
        verify(foodService, times(1)).getFoodById(foodId);
    }

    @Test
    void testGetFoodByIdNotFound() throws Exception {
        // 准备测试数据
        Integer foodId = 999;

        // 模拟服务层返回null（食品不存在）
        when(foodService.getFoodById(foodId)).thenReturn(null);

        // 执行测试
        mockMvc.perform(get("/api/food/{foodId}", foodId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(500))
                .andExpect(jsonPath("$.msg").value("食品不存在"));
    }
}

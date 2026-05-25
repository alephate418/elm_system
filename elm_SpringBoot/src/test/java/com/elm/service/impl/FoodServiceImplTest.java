package com.elm.service.impl;

import com.elm.entity.Food;
import com.elm.mapper.FoodMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class FoodServiceImplTest {

    @Mock
    private FoodMapper foodMapper;

    @InjectMocks
    private FoodServiceImpl foodService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetFoodByBusinessIdSuccess() {
        // 准备测试数据
        Integer businessId = 1;
        List<Food> foods = new ArrayList<>();
        Food food1 = new Food();
        food1.setFoodId(1);
        food1.setBusinessId(businessId);
        food1.setFoodName("宫保鸡丁");
        foods.add(food1);

        Food food2 = new Food();
        food2.setFoodId(2);
        food2.setBusinessId(businessId);
        food2.setFoodName("鱼香肉丝");
        foods.add(food2);

        // 模拟Mapper层返回
        when(foodMapper.getFoodByBusinessId(businessId)).thenReturn(foods);

        // 执行测试
        List<Food> result = foodService.getFoodByBusinessId(businessId);

        // 验证结果
        assertNotNull(result);
        assertEquals(2, result.size());
        verify(foodMapper, times(1)).getFoodByBusinessId(businessId);
    }

    @Test
    void testGetFoodByBusinessIdEmpty() {
        // 准备测试数据
        Integer businessId = 1;

        // 模拟Mapper层返回空列表
        when(foodMapper.getFoodByBusinessId(businessId)).thenReturn(new ArrayList<>());

        // 执行测试
        List<Food> result = foodService.getFoodByBusinessId(businessId);

        // 验证结果
        assertNotNull(result);
        assertTrue(result.isEmpty());
        verify(foodMapper, times(1)).getFoodByBusinessId(businessId);
    }

    @Test
    void testGetFoodByIdSuccess() {
        // 准备测试数据
        Integer foodId = 1;
        Food food = new Food();
        food.setFoodId(foodId);
        food.setFoodName("宫保鸡丁");
        food.setFoodPrice(25.0);

        // 模拟Mapper层返回
        when(foodMapper.getFoodById(foodId)).thenReturn(food);

        // 执行测试
        Food result = foodService.getFoodById(foodId);

        // 验证结果
        assertNotNull(result);
        assertEquals(foodId, result.getFoodId());
        assertEquals("宫保鸡丁", result.getFoodName());
        verify(foodMapper, times(1)).getFoodById(foodId);
    }

    @Test
    void testGetFoodByIdNotFound() {
        // 准备测试数据
        Integer foodId = 999;

        // 模拟Mapper层返回null（食品不存在）
        when(foodMapper.getFoodById(foodId)).thenReturn(null);

        // 执行测试
        Food result = foodService.getFoodById(foodId);

        // 验证结果
        assertNull(result);
        verify(foodMapper, times(1)).getFoodById(foodId);
    }
}

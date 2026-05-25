package com.elm.service;

import com.elm.entity.Food;

import java.util.List;

/**
 * 食品业务逻辑接口
 */
public interface FoodService {
    // 根据商家ID查询食品列表
    List<Food> getFoodByBusinessId(Integer businessId);

    // 根据食品ID查询食品
    Food getFoodById(Integer foodId);
}
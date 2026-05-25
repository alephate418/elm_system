package com.elm.controller;

import com.elm.entity.Food;
import com.elm.service.FoodService;
import com.elm.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/food")
@CrossOrigin
public class FoodController {

    @Autowired
    private FoodService foodService;

    /**
     * 根据商家ID查询食品列表
     */
    @GetMapping("/list/{businessId}")
    public Result getFoodByBusinessId(@PathVariable Integer businessId) {
        List<Food> foodList = foodService.getFoodByBusinessId(businessId);
        return Result.success(foodList);
    }

    /**
     * 查询食品详情
     */
    @GetMapping("/{foodId}")
    public Result getFoodById(@PathVariable Integer foodId) {
        Food food = foodService.getFoodById(foodId);
        if (food != null) {
            return Result.success(food);
        } else {
            return Result.error("食品不存在");
        }
    }
}
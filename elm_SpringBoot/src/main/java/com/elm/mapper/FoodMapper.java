package com.elm.mapper;

import com.elm.entity.Food;
import org.apache.ibatis.annotations.Mapper;

/**
 * 食品数据访问接口：定义操作food表的方法
 */
@Mapper
public interface FoodMapper {
    // 根据商家ID查询所有食品
    java.util.List<Food> getFoodByBusinessId(Integer businessId);

    // 根据食品ID查询食品
    Food getFoodById(Integer foodId);

}
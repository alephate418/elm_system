package com.elm.mapper;

import com.elm.entity.Cart;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 购物车数据访问接口：定义操作cart表的方法
 */
@Mapper
public interface CartMapper {


    // 根据用户ID和商家ID查询购物车
    List<Cart> getCartByUserIdAndBusinessId(@Param("userId") String userId, @Param("businessId") Integer businessId);

    // 新增购物车项
    int addCart(Cart cart);

    // 更新购物车项数量
    int updateCart(Cart cart);

    // 删除购物车项
    int deleteCart(Integer cartId);


    // 根据用户ID和食品ID查询购物车项
    Cart getCartByUserIdAndFoodId(@Param("userId") String userId, @Param("businessId") Integer businessId, @Param("foodId") Integer foodId);
}
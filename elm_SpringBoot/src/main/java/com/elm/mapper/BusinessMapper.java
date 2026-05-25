package com.elm.mapper;

import com.elm.entity.Business;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 商家数据访问接口：定义操作business表的方法
 */
@Mapper
public interface BusinessMapper {
    // 查询所有商家
    List<Business> getAllBusiness();

    // 根据商家ID查询商家
    Business getBusinessById(Integer businessId);

    // 根据分类ID查询商家
    java.util.List<Business> getBusinessByOrderTypeId(Integer orderTypeId);

    // 根据商家名称搜索商家
    java.util.List<Business> searchBusiness(@Param("keyword") String keyword);
}
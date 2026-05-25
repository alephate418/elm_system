package com.elm.service;

import com.elm.entity.Business;

import java.util.List;

/**
 * 商家业务逻辑接口
 */
public interface BusinessService {
    List<Business> list();
    // 根据分类查询商家列表
    List<Business> getBusinessByOrderType(Integer orderTypeId);

    // 根据商家ID查询商家详情
    Business getBusinessById(Integer businessId);

    // 搜索商家
    List<Business> searchBusiness(String keyword);
}
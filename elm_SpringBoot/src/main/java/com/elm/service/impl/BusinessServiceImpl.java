package com.elm.service.impl;

import com.elm.entity.Business;
import com.elm.mapper.BusinessMapper;
import com.elm.service.BusinessService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BusinessServiceImpl implements BusinessService {

    @Autowired
    private BusinessMapper businessMapper;

    @Override
    public List<Business> list() {
        return businessMapper.getAllBusiness();
    }

    @Override
    public List<Business> getBusinessByOrderType(Integer orderTypeId) {
        return businessMapper.getBusinessByOrderTypeId(orderTypeId);
    }

    @Override
    public Business getBusinessById(Integer businessId) {
        return businessMapper.getBusinessById(businessId);
    }

    @Override
    public List<Business> searchBusiness(String keyword) {
        return businessMapper.searchBusiness(keyword);
    }
}
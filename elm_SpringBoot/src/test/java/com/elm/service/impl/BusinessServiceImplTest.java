package com.elm.service.impl;

import com.elm.entity.Business;
import com.elm.mapper.BusinessMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class BusinessServiceImplTest {

    @Mock
    private BusinessMapper businessMapper;

    @InjectMocks
    private BusinessServiceImpl businessService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetBusinessByOrderTypeSuccess() {
        // 准备测试数据
        Integer orderTypeId = 1;
        List<Business> businesses = new ArrayList<>();
        Business business1 = new Business();
        business1.setBusinessId(1);
        business1.setBusinessName("商家1");
        businesses.add(business1);

        Business business2 = new Business();
        business2.setBusinessId(2);
        business2.setBusinessName("商家2");
        businesses.add(business2);

        // 模拟Mapper层返回
        when(businessMapper.getBusinessByOrderTypeId(orderTypeId)).thenReturn(businesses);

        // 执行测试
        List<Business> result = businessService.getBusinessByOrderType(orderTypeId);

        // 验证结果
        assertNotNull(result);
        assertEquals(2, result.size());
        verify(businessMapper, times(1)).getBusinessByOrderTypeId(orderTypeId);
    }

    @Test
    void testGetBusinessByOrderTypeEmpty() {
        // 准备测试数据
        Integer orderTypeId = 1;

        // 模拟Mapper层返回空列表
        when(businessMapper.getBusinessByOrderTypeId(orderTypeId)).thenReturn(new ArrayList<>());

        // 执行测试
        List<Business> result = businessService.getBusinessByOrderType(orderTypeId);

        // 验证结果
        assertNotNull(result);
        assertTrue(result.isEmpty());
        verify(businessMapper, times(1)).getBusinessByOrderTypeId(orderTypeId);
    }

    @Test
    void testGetBusinessByIdSuccess() {
        // 准备测试数据
        Integer businessId = 1;
        Business business = new Business();
        business.setBusinessId(businessId);
        business.setBusinessName("测试商家");
        business.setBusinessAddress("测试地址");

        // 模拟Mapper层返回
        when(businessMapper.getBusinessById(businessId)).thenReturn(business);

        // 执行测试
        Business result = businessService.getBusinessById(businessId);

        // 验证结果
        assertNotNull(result);
        assertEquals(businessId, result.getBusinessId());
        verify(businessMapper, times(1)).getBusinessById(businessId);
    }

    @Test
    void testGetBusinessByIdNotFound() {
        // 准备测试数据
        Integer businessId = 999;

        // 模拟Mapper层返回null（商家不存在）
        when(businessMapper.getBusinessById(businessId)).thenReturn(null);

        // 执行测试
        Business result = businessService.getBusinessById(businessId);

        // 验证结果
        assertNull(result);
        verify(businessMapper, times(1)).getBusinessById(businessId);
    }

    @Test
    void testSearchBusinessSuccess() {
        // 准备测试数据
        String keyword = "测试";        
        List<Business> businesses = new ArrayList<>();
        Business business1 = new Business();
        business1.setBusinessId(1);
        business1.setBusinessName("测试商家1");
        businesses.add(business1);

        Business business2 = new Business();
        business2.setBusinessId(2);
        business2.setBusinessName("测试商家2");
        businesses.add(business2);

        // 模拟Mapper层返回
        when(businessMapper.searchBusiness(keyword)).thenReturn(businesses);

        // 执行测试
        List<Business> result = businessService.searchBusiness(keyword);

        // 验证结果
        assertNotNull(result);
        assertEquals(2, result.size());
        verify(businessMapper, times(1)).searchBusiness(keyword);
    }

    @Test
    void testSearchBusinessWithEmptyKeyword() {
        // 准备测试数据
        String keyword = "";

        // 模拟Mapper层返回
        List<Business> businesses = new ArrayList<>();
        when(businessMapper.searchBusiness(keyword)).thenReturn(businesses);

        // 执行测试
        List<Business> result = businessService.searchBusiness(keyword);

        // 验证结果
        assertNotNull(result);
        assertEquals(0, result.size());
        verify(businessMapper, times(1)).searchBusiness(keyword);
    }

    @Test
    void testSearchBusinessNoResults() {
        // 准备测试数据
        String keyword = "不存在的关键词";

        // 模拟Mapper层返回空列表
        when(businessMapper.searchBusiness(keyword)).thenReturn(new ArrayList<>());

        // 执行测试
        List<Business> result = businessService.searchBusiness(keyword);

        // 验证结果
        assertNotNull(result);
        assertTrue(result.isEmpty());
        verify(businessMapper, times(1)).searchBusiness(keyword);
    }
}

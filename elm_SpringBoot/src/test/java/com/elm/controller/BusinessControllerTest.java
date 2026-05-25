package com.elm.controller;

import com.elm.entity.Business;
import com.elm.service.BusinessService;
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

class BusinessControllerTest {

    private MockMvc mockMvc;

    @Mock
    private BusinessService businessService;

    @InjectMocks
    private BusinessController businessController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(businessController).build();
    }

    @Test
    void testGetAllBusiness() throws Exception {
        // 准备测试数据
        List<Business> businessList = new ArrayList<>();
        Business business = new Business();
        business.setBusinessId(1);
        business.setBusinessName("测试商家");
        business.setBusinessAddress("北京市海淀区");
        businessList.add(business);

        // 模拟服务层返回
        when(businessService.getBusinessByOrderType(null)).thenReturn(businessList);

        // 执行测试
        mockMvc.perform(get("/api/business/list"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.msg").value("操作成功"))
                .andExpect(jsonPath("$.data[0].businessId").value(1))
                .andExpect(jsonPath("$.data[0].businessName").value("测试商家"));

        // 验证服务层方法被调用
        verify(businessService, times(1)).getBusinessByOrderType(null);
    }

    @Test
    void testGetBusinessByOrderType() throws Exception {
        // 准备测试数据
        Integer orderTypeId = 1;
        List<Business> businessList = new ArrayList<>();
        Business business = new Business();
        business.setBusinessId(1);
        business.setBusinessName("测试商家");
        business.setOrderTypeId(orderTypeId);
        businessList.add(business);

        // 模拟服务层返回
        when(businessService.getBusinessByOrderType(orderTypeId)).thenReturn(businessList);

        // 执行测试
        mockMvc.perform(get("/api/business/list/{orderTypeId}", orderTypeId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.msg").value("操作成功"))
                .andExpect(jsonPath("$.data[0].businessId").value(1))
                .andExpect(jsonPath("$.data[0].orderTypeId").value(orderTypeId));

        // 验证服务层方法被调用
        verify(businessService, times(1)).getBusinessByOrderType(orderTypeId);
    }

    @Test
    void testGetBusinessByIdSuccess() throws Exception {
        // 准备测试数据
        Integer businessId = 1;
        Business business = new Business();
        business.setBusinessId(businessId);
        business.setBusinessName("测试商家");
        business.setBusinessAddress("北京市海淀区");

        // 模拟服务层返回
        when(businessService.getBusinessById(businessId)).thenReturn(business);

        // 执行测试
        mockMvc.perform(get("/api/business/detail/{businessId}", businessId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.msg").value("操作成功"))
                .andExpect(jsonPath("$.data.businessId").value(businessId))
                .andExpect(jsonPath("$.data.businessName").value("测试商家"));

        // 验证服务层方法被调用
        verify(businessService, times(1)).getBusinessById(businessId);
    }

    @Test
    void testGetBusinessByIdNotFound() throws Exception {
        // 准备测试数据
        Integer businessId = 999;

        // 模拟服务层返回null（商家不存在）
        when(businessService.getBusinessById(businessId)).thenReturn(null);

        // 执行测试
        mockMvc.perform(get("/api/business/detail/{businessId}", businessId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(500))
                .andExpect(jsonPath("$.msg").value("商家不存在"));
    }

    @Test
    void testSearchBusinessSuccess() throws Exception {
        // 准备测试数据
        String keyword = "测试";
        List<Business> businessList = new ArrayList<>();
        Business business = new Business();
        business.setBusinessId(1);
        business.setBusinessName("测试商家");
        businessList.add(business);

        // 模拟服务层返回
        when(businessService.searchBusiness(keyword)).thenReturn(businessList);

        // 执行测试
        mockMvc.perform(get("/api/business/search")
                .param("keyword", keyword))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.msg").value("操作成功"))
                .andExpect(jsonPath("$.data[0].businessName").value("测试商家"));

        // 验证服务层方法被调用
        verify(businessService, times(1)).searchBusiness(keyword);
    }

    @Test
    void testSearchBusinessWithEmptyKeyword() throws Exception {
        // 执行测试：空搜索关键词
        mockMvc.perform(get("/api/business/search")
                .param("keyword", ""))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(400))
                .andExpect(jsonPath("$.msg").value("搜索关键词不能为空"));
    }
}

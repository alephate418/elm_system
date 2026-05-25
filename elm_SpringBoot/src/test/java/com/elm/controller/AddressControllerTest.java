package com.elm.controller;

import com.elm.entity.DeliveryAddress;
import com.elm.service.AddressService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.ArrayList;
import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class AddressControllerTest {

    private MockMvc mockMvc;
    private ObjectMapper objectMapper;

    @Mock
    private AddressService addressService;

    @InjectMocks
    private AddressController addressController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(addressController).build();
        objectMapper = new ObjectMapper();
    }

    @Test
    void testGetAddressByUserIdSuccess() throws Exception {
        // 准备测试数据
        String userId = "testUser";
        List<DeliveryAddress> addressList = new ArrayList<>();
        DeliveryAddress address = new DeliveryAddress();
        address.setDaId(1);
        address.setUserId(userId);
        address.setContactName("张三");
        address.setContactTel("13800138000");
        address.setAddress("北京市海淀区");
        addressList.add(address);

        // 模拟服务层返回
        when(addressService.getAddressByUserId(userId)).thenReturn(addressList);

        // 执行测试
        mockMvc.perform(get("/api/address/list")
                .param("userId", userId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.msg").value("操作成功"))
                .andExpect(jsonPath("$.data[0].userId").value(userId))
                .andExpect(jsonPath("$.data[0].contactName").value("张三"));

        // 验证服务层方法被调用
        verify(addressService, times(1)).getAddressByUserId(userId);
    }

    @Test
    void testGetAddressByUserIdWithEmptyParam() throws Exception {
        // 执行测试：空用户ID
        mockMvc.perform(get("/api/address/list")
                .param("userId", ""))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(400))
                .andExpect(jsonPath("$.msg").value("用户ID不能为空"));
    }

    @Test
    void testGetAddressByIdSuccess() throws Exception {
        // 准备测试数据
        Integer daId = 1;
        DeliveryAddress address = new DeliveryAddress();
        address.setDaId(daId);
        address.setUserId("testUser");
        address.setContactName("张三");
        address.setContactTel("13800138000");
        address.setAddress("北京市海淀区");

        // 模拟服务层返回
        when(addressService.getAddressById(daId)).thenReturn(address);

        // 执行测试
        mockMvc.perform(get("/api/address/detail/{daId}", daId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.msg").value("操作成功"))
                .andExpect(jsonPath("$.data.daId").value(daId))
                .andExpect(jsonPath("$.data.contactName").value("张三"));

        // 验证服务层方法被调用
        verify(addressService, times(1)).getAddressById(daId);
    }

    @Test
    void testGetAddressByIdNotFound() throws Exception {
        // 准备测试数据
        Integer daId = 999;

        // 模拟服务层返回null（地址不存在）
        when(addressService.getAddressById(daId)).thenReturn(null);

        // 执行测试
        mockMvc.perform(get("/api/address/detail/{daId}", daId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(500))
                .andExpect(jsonPath("$.msg").value("地址不存在"));
    }

    @Test
    void testAddAddressSuccess() throws Exception {
        // 准备测试数据
        DeliveryAddress address = new DeliveryAddress();
        address.setUserId("testUser");
        address.setContactName("张三");
        address.setContactTel("13800138000");
        address.setAddress("北京市海淀区");

        // 模拟服务层返回
        when(addressService.addAddress(address)).thenReturn(true);

        // 执行测试
        mockMvc.perform(post("/api/address/add")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(address)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.msg").value("操作成功"))
                .andExpect(jsonPath("$.data").value("地址添加成功"));

        // 验证服务层方法被调用
        verify(addressService, times(1)).addAddress(address);
    }

    @Test
    void testAddAddressWithMissingParams() throws Exception {
        // 准备测试数据：缺少必要参数
        DeliveryAddress address = new DeliveryAddress();
        address.setUserId("testUser");
        // 缺少contactName、contactTel和address

        // 执行测试
        mockMvc.perform(post("/api/address/add")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(address)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(400))
                .andExpect(jsonPath("$.msg").value("请填写完整的地址信息"));
    }

    @Test
    void testAddAddressFailure() throws Exception {
        // 准备测试数据
        DeliveryAddress address = new DeliveryAddress();
        address.setUserId("testUser");
        address.setContactName("张三");
        address.setContactTel("13800138000");
        address.setAddress("北京市海淀区");

        // 模拟服务层返回失败
        when(addressService.addAddress(address)).thenReturn(false);

        // 执行测试
        mockMvc.perform(post("/api/address/add")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(address)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(500))
                .andExpect(jsonPath("$.msg").value("地址添加失败"));
    }

    @Test
    void testUpdateAddressSuccess() throws Exception {
        // 准备测试数据
        DeliveryAddress address = new DeliveryAddress();
        address.setDaId(1);
        address.setUserId("testUser");
        address.setContactName("张三");
        address.setContactTel("13800138000");
        address.setAddress("北京市朝阳区");

        // 模拟服务层返回
        when(addressService.updateAddress(address)).thenReturn(true);

        // 执行测试
        mockMvc.perform(post("/api/address/update")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(address)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.msg").value("操作成功"))
                .andExpect(jsonPath("$.data").value("地址更新成功"));

        // 验证服务层方法被调用
        verify(addressService, times(1)).updateAddress(address);
    }

    @Test
    void testUpdateAddressWithMissingDaId() throws Exception {
        // 准备测试数据：缺少地址ID
        DeliveryAddress address = new DeliveryAddress();
        address.setUserId("testUser");
        address.setContactName("张三");
        address.setContactTel("13800138000");
        address.setAddress("北京市朝阳区");

        // 执行测试
        mockMvc.perform(post("/api/address/update")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(address)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(400))
                .andExpect(jsonPath("$.msg").value("地址ID不能为空"));
    }

    @Test
    void testUpdateAddressFailure() throws Exception {
        // 准备测试数据
        DeliveryAddress address = new DeliveryAddress();
        address.setDaId(1);
        address.setUserId("testUser");
        address.setContactName("张三");
        address.setContactTel("13800138000");
        address.setAddress("北京市朝阳区");

        // 模拟服务层返回失败
        when(addressService.updateAddress(address)).thenReturn(false);

        // 执行测试
        mockMvc.perform(post("/api/address/update")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(address)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(500))
                .andExpect(jsonPath("$.msg").value("地址更新失败"));
    }

    @Test
    void testDeleteAddressSuccess() throws Exception {
        // 准备测试数据
        Integer daId = 1;

        // 模拟服务层返回
        when(addressService.deleteAddress(daId)).thenReturn(true);

        // 执行测试
        mockMvc.perform(post("/api/address/delete/{daId}", daId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.msg").value("操作成功"))
                .andExpect(jsonPath("$.data").value("地址删除成功"));

        // 验证服务层方法被调用
        verify(addressService, times(1)).deleteAddress(daId);
    }

    @Test
    void testDeleteAddressFailure() throws Exception {
        // 准备测试数据
        Integer daId = 1;

        // 模拟服务层返回失败
        when(addressService.deleteAddress(daId)).thenReturn(false);

        // 执行测试
        mockMvc.perform(post("/api/address/delete/{daId}", daId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(500))
                .andExpect(jsonPath("$.msg").value("地址删除失败"));
    }
}

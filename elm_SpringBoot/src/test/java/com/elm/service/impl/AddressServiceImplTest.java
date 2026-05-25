package com.elm.service.impl;

import com.elm.entity.DeliveryAddress;
import com.elm.mapper.AddressMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class AddressServiceImplTest {

    @Mock
    private AddressMapper addressMapper;

    @InjectMocks
    private AddressServiceImpl addressService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetAddressByUserIdSuccess() {
        // 准备测试数据
        String userId = "testUser";
        List<DeliveryAddress> addresses = new ArrayList<>();
        DeliveryAddress address1 = new DeliveryAddress();
        address1.setDaId(1);
        address1.setUserId(userId);
        address1.setContactName("张三");
        addresses.add(address1);

        DeliveryAddress address2 = new DeliveryAddress();
        address2.setDaId(2);
        address2.setUserId(userId);
        address2.setContactName("李四");
        addresses.add(address2);

        // 模拟Mapper层返回
        when(addressMapper.getAddressByUserId(userId)).thenReturn(addresses);

        // 执行测试
        List<DeliveryAddress> result = addressService.getAddressByUserId(userId);

        // 验证结果
        assertNotNull(result);
        assertEquals(2, result.size());
        verify(addressMapper, times(1)).getAddressByUserId(userId);
    }

    @Test
    void testAddAddressSuccess() {
        // 准备测试数据
        DeliveryAddress address = new DeliveryAddress();
        address.setUserId("testUser");
        address.setContactName("张三");
        address.setIsDefault(0);

        // 模拟Mapper层返回
        when(addressMapper.addAddress(address)).thenReturn(1);

        // 执行测试
        boolean result = addressService.addAddress(address);

    }

    @Test
    void testAddDefaultAddressSuccess() {
        // 准备测试数据
        DeliveryAddress address = new DeliveryAddress();
        address.setUserId("testUser");
        address.setContactName("张三");
        address.setIsDefault(1);

        // 模拟Mapper层返回
        when(addressMapper.addAddress(address)).thenReturn(1);

        // 执行测试
        boolean result = addressService.addAddress(address);

        // 验证结果
        verify(addressMapper, times(1)).addAddress(address);
    }

    @Test
    void testAddAddressFailure() {
        // 准备测试数据
        DeliveryAddress address = new DeliveryAddress();
        address.setUserId("testUser");
        address.setContactName("张三");
        address.setIsDefault(0);

        // 模拟Mapper层返回0（新增失败）
        when(addressMapper.addAddress(address)).thenReturn(0);

        // 执行测试
        boolean result = addressService.addAddress(address);

        // 验证结果
        assertFalse(result);
        verify(addressMapper, times(1)).addAddress(address);
    }

    @Test
    void testUpdateAddressSuccess() {
        // 准备测试数据
        DeliveryAddress address = new DeliveryAddress();
        address.setDaId(1);
        address.setUserId("testUser");
        address.setContactName("张三");
        address.setIsDefault(0);

        // 模拟Mapper层返回
        when(addressMapper.updateAddress(address)).thenReturn(1);

        // 执行测试
        boolean result = addressService.updateAddress(address);

        // 验证结果
        assertTrue(result);
        verify(addressMapper, times(1)).updateAddress(address);

    }

    @Test
    void testUpdateDefaultAddressSuccess() {
        // 准备测试数据
        DeliveryAddress address = new DeliveryAddress();
        address.setDaId(1);
        address.setUserId("testUser");
        address.setContactName("张三");
        address.setIsDefault(1);

        // 模拟Mapper层返回
        when(addressMapper.updateAddress(address)).thenReturn(1);

        // 执行测试
        boolean result = addressService.updateAddress(address);

        // 验证结果
        assertTrue(result);
        verify(addressMapper, times(1)).updateAddress(address);
    }

    @Test
    void testUpdateAddressFailure() {
        // 准备测试数据
        DeliveryAddress address = new DeliveryAddress();
        address.setDaId(1);
        address.setUserId("testUser");
        address.setContactName("张三");
        address.setIsDefault(0);

        // 模拟Mapper层返回0（更新失败）
        when(addressMapper.updateAddress(address)).thenReturn(0);

        // 执行测试
        boolean result = addressService.updateAddress(address);

        // 验证结果
        assertFalse(result);
        verify(addressMapper, times(1)).updateAddress(address);
    }

    @Test
    void testDeleteAddressSuccess() {
        // 准备测试数据
        Integer daId = 1;

        // 模拟Mapper层返回
        when(addressMapper.deleteAddress(daId)).thenReturn(1);

        // 执行测试
        boolean result = addressService.deleteAddress(daId);

        // 验证结果
        assertTrue(result);
        verify(addressMapper, times(1)).deleteAddress(daId);
    }

    @Test
    void testDeleteAddressFailure() {
        // 准备测试数据
        Integer daId = 1;

        // 模拟Mapper层返回0（删除失败）
        when(addressMapper.deleteAddress(daId)).thenReturn(0);

        // 执行测试
        boolean result = addressService.deleteAddress(daId);

        // 验证结果
        assertFalse(result);
        verify(addressMapper, times(1)).deleteAddress(daId);
    }

    @Test
    void testGetAddressByIdSuccess() {
        // 准备测试数据
        Integer daId = 1;
        DeliveryAddress address = new DeliveryAddress();
        address.setDaId(daId);
        address.setContactName("张三");

        // 模拟Mapper层返回
        when(addressMapper.getAddressById(daId)).thenReturn(address);

        // 执行测试
        DeliveryAddress result = addressService.getAddressById(daId);

        // 验证结果
        assertNotNull(result);
        assertEquals(daId, result.getDaId());
        verify(addressMapper, times(1)).getAddressById(daId);
    }

    @Test
    void testGetAddressByIdNotFound() {
        // 准备测试数据
        Integer daId = 999;

        // 模拟Mapper层返回null（地址不存在）
        when(addressMapper.getAddressById(daId)).thenReturn(null);

        // 执行测试
        DeliveryAddress result = addressService.getAddressById(daId);

        // 验证结果
        assertNull(result);
        verify(addressMapper, times(1)).getAddressById(daId);
    }
}

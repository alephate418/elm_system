package com.elm.service;

import com.elm.entity.DeliveryAddress;

import java.util.List;

/**
 * 地址业务逻辑接口
 */
public interface AddressService {
    // 查询用户的所有地址
    List<DeliveryAddress> getAddressByUserId(String userId);

    // 新增地址
    boolean addAddress(DeliveryAddress address);

    // 更新地址
    boolean updateAddress(DeliveryAddress address);

    // 删除地址
    boolean deleteAddress(Integer daId);

    // 根据地址ID查询地址
    DeliveryAddress getAddressById(Integer daId);
}
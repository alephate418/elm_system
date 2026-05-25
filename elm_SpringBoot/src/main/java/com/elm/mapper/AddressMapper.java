package com.elm.mapper;

import com.elm.entity.DeliveryAddress;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface AddressMapper {
    // 根据用户ID查询所有地址
    java.util.List<DeliveryAddress> getAddressByUserId(String userId);

    // 根据地址ID查询地址
    DeliveryAddress getAddressById(Integer daId);

    // 新增地址
    int addAddress(DeliveryAddress address);

    // 修改地址
    int updateAddress(DeliveryAddress address);

    // 删除地址
    int deleteAddress(Integer daId);

}
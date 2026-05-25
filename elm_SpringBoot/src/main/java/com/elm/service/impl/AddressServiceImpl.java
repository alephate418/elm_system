package com.elm.service.impl;

import com.elm.entity.DeliveryAddress;
import com.elm.mapper.AddressMapper;
import com.elm.service.AddressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
public class AddressServiceImpl implements AddressService {

    @Autowired
    private AddressMapper addressMapper;

    @Override
    public List<DeliveryAddress> getAddressByUserId(String userId) {
        return addressMapper.getAddressByUserId(userId);
    }

    @Override
    public boolean addAddress(DeliveryAddress address) {
        return addressMapper.addAddress(address) > 0;
    }

    @Override
    public boolean updateAddress(DeliveryAddress address) {
        return addressMapper.updateAddress(address) > 0;
    }

    @Override
    public boolean deleteAddress(Integer daId) {
        return addressMapper.deleteAddress(daId) > 0;
    }

    @Override
    public DeliveryAddress getAddressById(Integer daId) {
        return addressMapper.getAddressById(daId);
    }
}
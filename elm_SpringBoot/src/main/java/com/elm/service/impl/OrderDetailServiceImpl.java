package com.elm.service.impl;

import com.elm.entity.OrderDetail;
import com.elm.service.OrderDetailService;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class OrderDetailServiceImpl implements OrderDetailService {
    @Override
    public boolean batchAddOrderDetail(List<OrderDetail> orderDetailList) {
        return false;
    }

    @Override
    public List<OrderDetail> getByOrderId(String orderId) {
        return List.of();
    }
}

package com.elm.controller;

import com.elm.entity.Business;
import com.elm.entity.DeliveryAddress;
import com.elm.entity.Orders;
import com.elm.entity.OrderDetail;
import com.elm.service.AddressService;
import com.elm.service.BusinessService;
import com.elm.service.OrderDetailService;
import com.elm.service.OrderService;
import com.elm.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/order")
@CrossOrigin
public class OrderController {
//    自动帮找到并注入（赋值）当前类中需要的依赖对象
    @Autowired
    private OrderService orderService;
    @Autowired
    private OrderDetailService orderDetailService;
    @Autowired
    private BusinessService businessService;
    @Autowired
    private AddressService addressService;

    /**
     * 创建订单
     */
    @PostMapping("/create")
    public Result createOrder(@RequestBody OrderVO orderVO) {
        // 验证参数
        if (orderVO.getOrder() == null || orderVO.getOrderDetailList() == null ||
                orderVO.getOrderDetailList().isEmpty()) {
            return Result.paramError("参数错误");
        }

        try {
            String orderId = orderService.createOrder(orderVO.getOrder(), orderVO.getOrderDetailList());
            return Result.success(orderId);
        } catch (Exception e) {
            return Result.error("创建订单失败：" + e.getMessage());
        }
    }

    /**
     * 查询用户订单列表
     */
    @GetMapping("/list/{userId}")
    public Result getOrderList(@PathVariable String userId) {
        List<Orders> orderList = orderService.getOrderByUserId(userId);
        if (orderList.isEmpty()) {
            return Result.success(List.of()); // 空列表返回空数组，避免前端处理null
        }

        // 2. 构建OrderVO列表（联表查询关联数据）
        List<OrderVO> orderVOList = orderList.stream()
//                .filter(order -> 1 == order.getDelTag()) // 过滤已删除订单（delTag=1为正常）
                .map(order -> {
                    OrderVO orderVO = new OrderVO();
                    // 2.1 设置订单主信息
                    orderVO.setOrder(order);

                    // 2.2 查询订单明细列表（根据订单ID）
                    List<OrderDetail> detailList = orderDetailService.getByOrderId(order.getOrderId());
                    orderVO.setOrderDetailList(detailList);

                    // 2.3 查询商家名称（根据订单中的businessId）
                    if (order.getBusinessId() != null) {
                        Business business = businessService.getBusinessById(order.getBusinessId());
                        if (business != null) {
                            orderVO.setBusinessName(business.getBusinessName());
                        } else {
                            orderVO.setBusinessName("未知商家");
                        }
                    } else {
                        orderVO.setBusinessName("未知商家");
                    }

                    // 2.4 查询配送地址（根据订单中的daId）
                    if (order.getDaId() != null) {
                        DeliveryAddress address = addressService.getAddressById(Integer.valueOf(order.getDaId()));
                        if (address != null) {
                            orderVO.setAddress(address.getAddress());
                        } else {
                            orderVO.setAddress("未设置地址");
                        }
                    } else {
                        orderVO.setAddress("未设置地址");
                    }

                    return orderVO;
                })
                .collect(Collectors.toList());

        // 3. 返回统一结果（与前端示例格式对齐）
        return Result.success(orderVOList);

    }

    /**
     * 查询订单详情
     */
    @GetMapping("/{orderId}")
    public Result getOrderById(@PathVariable String orderId) {
        Orders order = orderService.getOrderById(orderId);
        if (order != null) {
            return Result.success(order);
        } else {
            return Result.error("订单不存在");
        }
    }

    /**
     * 支付订单
     */
    @PostMapping("/pay/{orderId}")
    public Result payOrder(@PathVariable String orderId) {
        boolean success = orderService.payOrder(orderId);
        if (success) {
            return Result.success("支付成功");
        } else {
            return Result.error("支付失败");
        }
    }

    // 内部静态类：接收创建订单的请求参数（订单+订单明细）
    static class OrderVO {
        private Orders order;
        private List<OrderDetail> orderDetailList;
        private String businessName;           // 商家名称（扩展字段）
        private String address;                // 配送地址（扩展字段）

        public String getBusinessName() {
            return businessName;
        }

        public void setBusinessName(String businessName) {
            this.businessName = businessName;
        }

        public String getAddress() {
            return address;
        }

        public void setAddress(String address) {
            this.address = address;
        }

        // get/set方法
        public Orders getOrder() {
            return order;
        }

        public void setOrder(Orders order) {
            this.order = order;
        }

        public List<OrderDetail> getOrderDetailList() {
            return orderDetailList;
        }

        public void setOrderDetailList(List<OrderDetail> orderDetailList) {
            this.orderDetailList = orderDetailList;
        }
    }
}
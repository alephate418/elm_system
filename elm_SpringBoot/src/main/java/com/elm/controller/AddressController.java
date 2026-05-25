package com.elm.controller;

import com.elm.entity.DeliveryAddress;
import com.elm.service.AddressService;
import com.elm.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/address")
@CrossOrigin
public class AddressController {

    @Autowired
    private AddressService addressService;

    /**
     * 查询用户所有地址
     */
    @GetMapping("/list")
    public Result getAddressByUserId(@RequestParam String userId) {
        if (userId == null || userId.trim().isEmpty()) {
            return Result.paramError("用户ID不能为空");
        }
        List<DeliveryAddress> addressList = addressService.getAddressByUserId(userId);
        return Result.success(addressList);
    }

    /**
     * 查询单个地址
     */
    @GetMapping("/detail/{daId}")
    public Result getAddressById(@PathVariable Integer daId) {
        if (daId == null) {
            return Result.paramError("地址ID不能为空");
        }
        DeliveryAddress address = addressService.getAddressById(daId);
        if (address != null) {
            return Result.success(address);
        } else {
            return Result.error("地址不存在");
        }
    }

    /**
     * 新增地址
     */
    @PostMapping("/add")
    public Result addAddress(@RequestBody DeliveryAddress address) {
        if (address.getUserId() == null || address.getUserId().trim().isEmpty() ||
                address.getContactName() == null || address.getContactName().trim().isEmpty() ||
                address.getContactTel() == null || address.getContactTel().trim().isEmpty() ||
                address.getAddress() == null || address.getAddress().trim().isEmpty()) {
            return Result.paramError("请填写完整的地址信息");
        }
        boolean success = addressService.addAddress(address);
        if (success) {
            return Result.success("地址添加成功");
        } else {
            return Result.error("地址添加失败");
        }
    }

//更新地址
    @PostMapping("/update")
    public Result updateAddress(@RequestBody DeliveryAddress address) {
        if (address.getDaId() == null) {
            return Result.paramError("地址ID不能为空");
        }
        boolean success = addressService.updateAddress(address);
        if (success) {
            return Result.success("地址更新成功");
        } else {
            return Result.error("地址更新失败");
        }
    }

//删除地址
    @DeleteMapping("/{daId}")
    public Result deleteAddress(@PathVariable Integer daId) {
        if (daId == null) {
            return Result.paramError("地址ID不能为空");
        }
        boolean success = addressService.deleteAddress(daId);
        if (success) {
            return Result.success("地址删除成功");
        } else {
            return Result.error("地址删除失败");
        }
    }
}
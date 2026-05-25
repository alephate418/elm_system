package com.elm.controller;

import com.elm.entity.Business;
import com.elm.service.BusinessService;
import com.elm.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/business")
@CrossOrigin
public class BusinessController {

    @Autowired
    private BusinessService businessService;
    /**
     * 根据分类查询商家
     */
    @GetMapping("/list/{orderTypeId}")
    public Result getBusinessByOrderType(@PathVariable Integer orderTypeId) {
        List<Business> businessList = businessService.getBusinessByOrderType(orderTypeId);
        return Result.success(businessList);
    }

    /**
     * 查询商家详情
     */
    @GetMapping("/detail/{businessId}")
    public Result getBusinessById(@PathVariable Integer businessId) {
        if (businessId == null) {
            return Result.paramError("商家ID不能为空");
        }
        Business business = businessService.getBusinessById(businessId);
        if (business != null) {
            return Result.success(business);
        } else {
            return Result.error("商家不存在");
        }
    }


////查询所有商家
//    @GetMapping("/list")
//    public Result getAllBusiness() {
//        List<Business> businessList = businessService.list();
//        return Result.success(businessList);
//    }
//
//

}
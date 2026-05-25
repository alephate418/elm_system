package com.elm.controller;

import com.elm.entity.Cart;
import com.elm.service.CartService;
import com.elm.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
@CrossOrigin
public class CartController {

    @Autowired
    private CartService cartService;

    /**
     * 查询用户在某个商家的购物车
     */
    @GetMapping("/list")
    public Result getCartList(@RequestParam String userId, @RequestParam Integer businessId) {
        List<Cart> cartList = cartService.getCartByUserIdAndBusinessId(userId, businessId);
        return Result.success(cartList);
    }

    /**
     * 添加商品到购物车
     */
    @PostMapping("/add")
    public Result addCart(@RequestBody Cart cart) {
        if (cart.getUserId() == null || cart.getBusinessId() == null ||
                cart.getFoodId() == null || cart.getQuantity() == null || cart.getQuantity() < 1) {
            return Result.paramError("参数错误");
        }

        boolean success = cartService.addCart(cart);
        if (success) {
            return Result.success("添加购物车成功");
        } else {
            return Result.error("添加购物车失败");
        }
    }

//更新购物车数量
    @PostMapping("/update")
    public Result updateCartQuantity(@RequestParam Integer cartId, @RequestParam Integer quantity) {
        if (cartId == null || quantity == null || quantity < 1) {
            return Result.paramError("参数错误");
        }

        boolean success = cartService.updateCartQuantity(cartId, quantity);
        if (success) {
            return Result.success("更新成功");
        } else {
            return Result.error("更新失败");
        }
    }

    /**
     * 删除购物车商品
     */
    @GetMapping("/delete/{cartId}")
    public Result deleteCart(@PathVariable Integer cartId) {
        boolean success = cartService.deleteCart(cartId);
        if (success) {
            return Result.success("删除成功");
        } else {
            return Result.error("删除失败");
        }
    }
}
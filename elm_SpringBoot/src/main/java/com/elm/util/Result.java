package com.elm.util;

/**
 * 统一返回结果封装：前后端数据交互统一格式，避免返回格式混乱
 * 包含状态码、提示信息、返回数据三个核心字段
 */
public class Result {
    private int code;       // 状态码（200=成功，500=失败）
    private String msg;     // 提示信息（如"登录成功"、"用户名不存在"）
    private Object data;    // 返回数据（如用户信息、商家列表等）

    /**
     * 成功响应（带数据）：用于查询类接口（如查商家列表、查用户信息）
     * @param data：要返回给前端的数据
     * @return Result对象（状态码200，提示"操作成功"）
     */
    public static Result success(Object data) {
        return new Result(200, "操作成功", data);
    }

    /**
     * 成功响应（无数据）：用于新增/修改/删除类接口（如注册、删除地址）
     * @return Result对象（状态码200，提示"操作成功"）
     */
    public static Result success() {
        return new Result(200, "操作成功", null);
    }

    /**
     * 失败响应：用于业务异常（如用户名密码错误、参数错误）
     * @param msg：失败提示信息
     * @return Result对象（状态码500，携带失败信息）
     */
    public static Result error(String msg) {
        return new Result(500, msg, null);
    }

    /**
     * 参数错误响应：用于参数验证失败（如必填字段为空、格式错误）
     * @param msg：参数错误提示信息
     * @return Result对象（状态码400，携带错误信息）
     */
    public static Result paramError(String msg) {
        return new Result(400, msg, null);
    }

    /**
     * 私有构造方法：禁止外部直接创建对象，必须通过静态方法创建
     * @param code：状态码
     * @param msg：提示信息
     * @param data：返回数据
     */
    private Result(int code, String msg, Object data) {
        this.code = code;
        this.msg = msg;
        this.data = data;
    }

    // Getter方法：前端需要获取这些字段的值（Setter不需要，因为通过静态方法赋值）
    public int getCode() { return code; }
    public String getMsg() { return msg; }
    public Object getData() { return data; }
}
package com.noflake.noflakebackend.vo;

import lombok.Data;

/**
 * 全局统一返回结果类
 * @param <T> 泛型，可以装任何数据类型
 */
@Data
public class Result<T> {

    private Integer code; // 状态码：200成功，400失败，401未登录等
    private String msg;   // 提示信息
    private T data;       // 具体返回的数据内容

    // 私有构造方法，强制使用下面的静态方法创建
    private Result(Integer code, String msg, T data) {
        this.code = code;
        this.msg = msg;
        this.data = data;
    }

    // 成功，无数据返回
    public static <T> Result<T> success() {
        return new Result<>(200, "操作成功", null);
    }

    // 成功，带有数据返回
    public static <T> Result<T> success(T data) {
        return new Result<>(200, "操作成功", data);
    }

    // 成功，自定义提示语和数据
    public static <T> Result<T> success(String msg, T data) {
        return new Result<>(200, msg, data);
    }

    // 失败，自定义错误提示
    public static <T> Result<T> error(String msg) {
        return new Result<>(400, msg, null);
    }

    // 失败，自定义状态码和提示
    public static <T> Result<T> error(Integer code, String msg) {
        return new Result<>(code, msg, null);
    }
}
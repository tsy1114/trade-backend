package com.trade.trade_backend.utils;

import lombok.Data;

@Data
public class Result {
    private Integer code;
    private String message;
    private Object data;

    private Result(Integer code, String message, Object data) {
        this.code = code;
        this.message = message;
        this.data = data;
    }

    public static Result success(Object data) {
        return new Result(200, "success", data);
    }

    public static Result success(String message) {
        return new Result(200, message, null);
    }

    public static Result error(String message) {
        return new Result(500, message, null);
    }
}

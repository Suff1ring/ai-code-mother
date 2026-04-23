package com.suff.aicodemotherbackend.common;

import com.suff.aicodemotherbackend.exception.ErrorCode;
import lombok.Data;

import java.io.Serializable;

/**
 * 它是给前端返回数据的 “统一信封”
 * 所有接口无论成功还是失败，都用这个类返回，让前端接收数据格式永远一致。
 * @param <T>
 */
@Data
public class BaseResponse<T> implements Serializable {

    private int code;

    private T data;

    private String message;

    public BaseResponse(int code, T data, String message) {
        this.code = code;
        this.data = data;
        this.message = message;
    }

    public BaseResponse(int code, T data) {
        this(code, data, "");
    }

    public BaseResponse(ErrorCode errorCode) {
        this(errorCode.getCode(), null, errorCode.getMessage());
    }
}

package com.suff.aicodemotherbackend.exception;

import lombok.Getter;

/**
 * 这个类是自定义异常类，负责抛出业务异常
 */
@Getter
public class BusinessException extends RuntimeException {

    /**
     * 错误码
     */
    private final int code;

    //使用场景throw new BusinessException(400, "参数不能为空");
    public BusinessException(int code, String message) {
        super(message);
        this.code = code;
    }
    //使用场景throw new BusinessException(ErrorCode.PARAMS_ERROR);
    public BusinessException(ErrorCode errorCode) {
        super(errorCode.getMessage());
        this.code = errorCode.getCode();
    }
    //使用场景throw new BusinessException(ErrorCode.PARAMS_ERROR, "参数不能为空");
    public BusinessException(ErrorCode errorCode, String message) {
        super(message);
        this.code = errorCode.getCode();
    }
}

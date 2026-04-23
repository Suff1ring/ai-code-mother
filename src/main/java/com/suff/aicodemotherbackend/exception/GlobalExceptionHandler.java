package com.suff.aicodemotherbackend.exception;

import com.suff.aicodemotherbackend.common.BaseResponse;
import com.suff.aicodemotherbackend.common.ResultUtils;
import io.swagger.v3.oas.annotations.Hidden;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * 这个类用于全局异常处理，捕获所有异常并返回给前端
 */
@Hidden
@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    //throw new BusinessException(400, "用户不存在");
    @ExceptionHandler(BusinessException.class)
    public BaseResponse<?> businessExceptionHandler(BusinessException e) {
        log.error("BusinessException", e);
        return ResultUtils.error(e.getCode(), e.getMessage());
    }

    //throw new RuntimeException("系统错误");
    @ExceptionHandler(RuntimeException.class)
    public BaseResponse<?> runtimeExceptionHandler(RuntimeException e) {
        log.error("RuntimeException", e);
        return ResultUtils.error(ErrorCode.SYSTEM_ERROR, "系统错误");
    }
}

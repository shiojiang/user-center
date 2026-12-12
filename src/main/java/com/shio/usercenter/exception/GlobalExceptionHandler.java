package com.shio.usercenter.exception;

import com.shio.usercenter.common.BaseResponse;
import com.shio.usercenter.common.ErrorCode;
import com.shio.usercenter.common.ResultUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * 全局异常处理器
 *
 * @author shio
 */
// Spring AOP 在调用方法前后进行额外处理
@RestControllerAdvice
// 记录日志
@Slf4j
public class GlobalExceptionHandler {
//    针对BusinessException异常做处理
    @ExceptionHandler(BusinessException.class)
    public BaseResponse businessExceptionHandler(BusinessException e) {
        log.error("businessException: {}", e.getMessage(), e);
        return ResultUtils.error(e.getCode(), e.getMessage(), e.getDescription());
    }

    @ExceptionHandler(RuntimeException.class)
    public BaseResponse runtimeExceptionHandler(RuntimeException e) {
        log.error("runTimeException", e);
//        系统异常就统一返回SYSTEM_ERROR给前端
        return ResultUtils.error(ErrorCode.SYSTEM_ERROR, e.getMessage(), "");
    }
}

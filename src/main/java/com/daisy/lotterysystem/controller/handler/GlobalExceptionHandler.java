package com.daisy.lotterysystem.controller.handler;

import com.daisy.lotterysystem.common.errorcode.GlobalErrorCodeConstants;
import com.daisy.lotterysystem.common.exception.ControllerException;
import com.daisy.lotterysystem.common.exception.ServiceException;
import com.daisy.lotterysystem.common.pojo.CommonResult;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;


@RestControllerAdvice //可以捕获全局抛出的异常
public class GlobalExceptionHandler{
    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);
    @ExceptionHandler(value = ServiceException.class)
    public CommonResult<String> serviceException(ServiceException e){
        // 1. 错误日志
        logger.error("serviceException",e);

        // 2.构造错误结果
        return CommonResult.error(
                GlobalErrorCodeConstants.INTERNAL_SERVER_ERROR.getCode(),
                e.getMessage()
        );
    }

    @ExceptionHandler(value = ControllerException.class)
    public CommonResult<String> controllerException(ControllerException e){
        // 1. 错误日志
        logger.error("controllerException",e);

        // 2.构造错误结果
        return CommonResult.error(
                GlobalErrorCodeConstants.INTERNAL_SERVER_ERROR.getCode(),
                e.getMessage()
        );
    }

    @ExceptionHandler(value = Exception.class)
    public CommonResult<String> exception(Exception e){
        // 1. 错误日志
        logger.error("服务异常",e);

        // 2.构造错误结果
        return CommonResult.error(
                GlobalErrorCodeConstants.INTERNAL_SERVER_ERROR.getCode(),
                e.getMessage()
        );
    }
}

package com.daisy.lotterysystem.common.exception;

import com.daisy.lotterysystem.common.ErrorCode;
import lombok.Data;
import lombok.EqualsAndHashCode;


@Data
@EqualsAndHashCode
public class ServiceException extends RuntimeException {
    /**
     * 异常码
     * @see com.daisy.lotterysystem.common.errorcode.ServiceErrorCodeConstants
     */
    private Integer code;
    private String message;

    //无参构造，为了序列化
    public ServiceException(){}

    public ServiceException(Integer code, String message) {
        this.code = code;
        this.message = message;
    }

    public ServiceException(ErrorCode errorCode){
        this.code = errorCode.getCode();
        this.message = errorCode.getMsg();
    }
}

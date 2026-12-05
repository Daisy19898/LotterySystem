package com.daisy.lotterysystem.common.errorcode;


import com.daisy.lotterysystem.common.ErrorCode;

public interface GlobalErrorCodeConstants {
    ErrorCode SUCCESS = new ErrorCode(200, "Success");

    // 系统异常
    ErrorCode INTERNAL_SERVER_ERROR = new ErrorCode(500, "Internal Server Error");

    // 未知错误
    ErrorCode UNKNOWN = new ErrorCode(999, "Unknown Error");
}

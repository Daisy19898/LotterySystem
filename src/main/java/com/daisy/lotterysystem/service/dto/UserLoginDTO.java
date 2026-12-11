package com.daisy.lotterysystem.service.dto;

import com.daisy.lotterysystem.service.enums.UserIdentityEnum;
import lombok.Data;

@Data
public class UserLoginDTO {
    /**
     * JWT令牌
     */
    private String token;
    /**
     * 用户身份
     */
    private UserIdentityEnum identity;
}

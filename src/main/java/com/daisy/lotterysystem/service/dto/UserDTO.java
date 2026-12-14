package com.daisy.lotterysystem.service.dto;

import com.daisy.lotterysystem.service.enums.UserIdentityEnum;
import lombok.Data;

@Data
public class UserDTO {
    private String userName;
    private String email;
    private Long userId;
    private String phoneNumber;
    private UserIdentityEnum identity;
}

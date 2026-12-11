package com.daisy.lotterysystem.controller.param;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.EqualsAndHashCode;


@Data
@EqualsAndHashCode(callSuper = true)

public class UserMessageLoginParam extends UserLoginParam {
    @NotBlank(message = "手机号或邮箱不能为空")
    private String loginName;
    @NotBlank(message = "验证码不能为空")
    private String verificationCode;

}

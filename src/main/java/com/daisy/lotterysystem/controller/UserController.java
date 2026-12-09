package com.daisy.lotterysystem.controller;

import com.daisy.lotterysystem.common.errorcode.ControllerErrorCodeConstants;
import com.daisy.lotterysystem.common.exception.ControllerException;
import com.daisy.lotterysystem.common.pojo.CommonResult;
import com.daisy.lotterysystem.common.utils.JacksonUtil;
import com.daisy.lotterysystem.controller.param.UserRegisterParam;
import com.daisy.lotterysystem.controller.result.UserRegisterResult;
import com.daisy.lotterysystem.service.UserService;
import com.daisy.lotterysystem.service.VerificationCodeService;
import com.daisy.lotterysystem.service.dto.UserRegisterDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.convert.ConversionService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping()
public class UserController {
    private static final Logger logger =  LoggerFactory.getLogger(UserController.class);
    @Autowired
    private UserService userService;
    @Autowired
    private ConversionService conversionService;
    @Autowired
    private VerificationCodeService verificationCodeService;

    /**
     * 注册
     */
    @RequestMapping("/register")
    public CommonResult<UserRegisterResult> userRegister(@Validated @RequestBody UserRegisterParam param) {
        // 打印 请求参数相关日志
        logger.info("userRegister UserRegisterParam: {}", JacksonUtil.writeValueAsString(param));
        // 调用service
        UserRegisterDTO userRegisterDTO = userService.register(param);
        return CommonResult.success(convertToUserRegisterResult(userRegisterDTO));
    }

    /**
     * 发送验证码服务
     * @param mail
     * @return
     */
    @RequestMapping("/verification-code/send")
    public CommonResult<Boolean> sendVerificationCode(@RequestBody String mail) {
        logger.info("sendVerificationCode mail: {}", mail);
        verificationCodeService.sendVerificationCode(mail);
        return CommonResult.success(Boolean.TRUE);
    }

    private UserRegisterResult convertToUserRegisterResult(UserRegisterDTO userRegisterDTO) {
        UserRegisterResult result = new UserRegisterResult();
        if(null == userRegisterDTO) {
            throw new ControllerException(ControllerErrorCodeConstants.REGISTER_ERROR);
        }

        result.setUserId(userRegisterDTO.getUserId());
        return result;
    }


}

package com.daisy.lotterysystem.controller;

import com.daisy.lotterysystem.common.errorcode.ControllerErrorCodeConstants;
import com.daisy.lotterysystem.common.exception.ControllerException;
import com.daisy.lotterysystem.common.pojo.CommonResult;
import com.daisy.lotterysystem.common.utils.JacksonUtil;
import com.daisy.lotterysystem.controller.param.UserMessageLoginParam;
import com.daisy.lotterysystem.controller.param.UserPasswordLoginParam;
import com.daisy.lotterysystem.controller.param.UserRegisterParam;
import com.daisy.lotterysystem.controller.result.BaseUserInfoResult;
import com.daisy.lotterysystem.controller.result.UserLoginResult;
import com.daisy.lotterysystem.controller.result.UserRegisterResult;
import com.daisy.lotterysystem.service.UserService;
import com.daisy.lotterysystem.service.VerificationCodeService;
import com.daisy.lotterysystem.service.dto.UserDTO;
import com.daisy.lotterysystem.service.dto.UserLoginDTO;
import com.daisy.lotterysystem.service.dto.UserRegisterDTO;
import com.daisy.lotterysystem.service.enums.UserIdentityEnum;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.convert.ConversionService;
import org.springframework.util.CollectionUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;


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
    public CommonResult<Boolean> sendVerificationCode(@RequestParam String mail) {
        logger.info("sendVerificationCode mail: {}", mail);
        verificationCodeService.sendVerificationCode(mail);
        return CommonResult.success(Boolean.TRUE);
    }

    /**
     * 密码登录
     * @param param
     * @return
     */
    @RequestMapping("password/login")
    public CommonResult<UserLoginResult> userPasswordLogin(
            @Validated @RequestBody UserPasswordLoginParam param){
        logger.info("userPasswordLogin UserPasswordLoginParam: {}", JacksonUtil.writeValueAsString(param));
        UserLoginDTO userLoginDTO = userService.login(param);
        return CommonResult.success(convertToUserLogin(userLoginDTO));
    }

    /**
     * 邮箱登录
     * @param param
     * @return
     */
    @RequestMapping("message/login")
    public CommonResult<UserLoginResult> userMessageLogin(
            @Validated @RequestBody UserMessageLoginParam param){
        logger.info("userMessageLogin UserMessageLoginParam: {}", JacksonUtil.writeValueAsString(param));
        UserLoginDTO userLoginDTO = userService.login(param);
        return CommonResult.success(convertToUserLogin(userLoginDTO));

    }


    /**
     *
     *
     * @param identity
     * @return
     */
    @RequestMapping("base-user/find-list")
    public CommonResult<List<BaseUserInfoResult>> findBaseUserInfo(String identity){
        logger.info("findBaseUserInfo identity: {}", identity);
        List<UserDTO> userDTOList = userService.findUserInfo(UserIdentityEnum.forName(identity));
        return CommonResult.success(convertToList(userDTOList));
    }

    private List<BaseUserInfoResult> convertToList(List<UserDTO> userDTOList) {
        if(CollectionUtils.isEmpty(userDTOList)){
            return Arrays.asList();
        }
        return userDTOList.stream().map(
                userDTO -> {
                    BaseUserInfoResult result = new BaseUserInfoResult();
                    result.setUserId(userDTO.getUserId());
                    result.setUserName(userDTO.getUserName());
                    result.setIdentity(userDTO.getIdentity().name());
                    return result;
                }
        ).collect(Collectors.toList());
    }

    private UserRegisterResult convertToUserRegisterResult(UserRegisterDTO userRegisterDTO) {
        UserRegisterResult result = new UserRegisterResult();
        if(null == userRegisterDTO) {
            throw new ControllerException(ControllerErrorCodeConstants.REGISTER_ERROR);
        }

        result.setUserId(userRegisterDTO.getUserId());
        return result;
    }

    private UserLoginResult convertToUserLogin(UserLoginDTO userLoginDTO) {
        UserLoginResult result = new UserLoginResult();
        if(null == userLoginDTO) {
            throw new ControllerException(ControllerErrorCodeConstants.LOGIN_ERROR);
        }
        result.setToken(userLoginDTO.getToken());
        result.setIdentity(userLoginDTO.getIdentity().name());

        return result;
    }


}

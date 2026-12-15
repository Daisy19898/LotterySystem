package com.daisy.lotterysystem.service;

import com.daisy.lotterysystem.controller.param.UserLoginParam;
import com.daisy.lotterysystem.controller.param.UserRegisterParam;
import com.daisy.lotterysystem.service.dto.UserDTO;
import com.daisy.lotterysystem.service.dto.UserLoginDTO;
import com.daisy.lotterysystem.service.dto.UserRegisterDTO;
import com.daisy.lotterysystem.service.enums.UserIdentityEnum;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface UserService {
    /**
     * 注册
     */
    UserRegisterDTO register(UserRegisterParam param);

    /**
     * 用户登录
     *   1. 验证码
     *   2. 密码
     * @param param
     * @return
     */
    UserLoginDTO login(UserLoginParam param);

    /**
     * 根据用户身份查询用户信息
     * @param identity
     * @return
     */
    List<UserDTO> findUserInfo(UserIdentityEnum identity);


}

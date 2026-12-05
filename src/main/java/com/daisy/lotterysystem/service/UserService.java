package com.daisy.lotterysystem.service;

import com.daisy.lotterysystem.controller.param.UserRegisterParam;
import com.daisy.lotterysystem.service.dto.UserRegisterDTO;
import org.springframework.stereotype.Service;

@Service
public interface UserService {
    /**
     * 注册
     */
    UserRegisterDTO register(UserRegisterParam param);
}

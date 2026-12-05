package com.daisy.lotterysystem.service.Impl;

import com.daisy.lotterysystem.common.errorcode.ServiceErrorCodeConstants;
import com.daisy.lotterysystem.common.exception.ServiceException;
import com.daisy.lotterysystem.common.utils.RegexUtil;
import com.daisy.lotterysystem.controller.param.UserRegisterParam;
import com.daisy.lotterysystem.dao.mapper.UserMapper;
import com.daisy.lotterysystem.service.UserService;
import com.daisy.lotterysystem.service.dto.UserRegisterDTO;
import com.daisy.lotterysystem.service.enums.UserIdentityEnum;
import jakarta.validation.constraints.NotBlank;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    UserMapper userMapper;

    @Override
    public UserRegisterDTO register(UserRegisterParam param) {
        // 1. 校验注册信息
        checkRegisterInfo(param);
        // 2. 加密私密数据  -> 构造DAO层

        // 3. 保存数据

        // 4. 构造返回

        UserRegisterDTO userRegisterDTO = new UserRegisterDTO();
        userRegisterDTO.setUserId(12L);
        return userRegisterDTO;
    }

    private void checkRegisterInfo(UserRegisterParam param) {
        if(null == param){
            throw new ServiceException(ServiceErrorCodeConstants.REGISTER_INFO_IS_EMPTY);
        }
        // 1. 校验邮箱格式 xxx@xxx.xxx
        if(!RegexUtil.checkMail(param.getMail())){
            throw new ServiceException(ServiceErrorCodeConstants.MAIL_ERROR);
        }

        //2. 校验手机号格式
        if(!RegexUtil.checkMobile(param.getPhoneNumber())){
            throw new ServiceException(ServiceErrorCodeConstants.PHONE_NUMBER_ERROR);
        }

        //3. 校验身份信息
        if(null==UserIdentityEnum.forName(param.getIdentity())) {
            throw new ServiceException(ServiceErrorCodeConstants.IDENTITY_ERROR);
        }

        //4. 校验管理员密码必填
        if(param.getIdentity().equalsIgnoreCase(UserIdentityEnum.ADMIN.name())
            && !StringUtils.hasText(param.getPassword())){
            throw new ServiceException(ServiceErrorCodeConstants.PASSWORD_IS_EMPTY);
        }

        //5. 密码格式 最少六位
        if(StringUtils.hasText(param.getPassword())
            && !RegexUtil.checkPassword(param.getPassword())){
            throw new ServiceException(ServiceErrorCodeConstants.PASSWORD_ERROR);
        }

        //6. 校验手机号、邮箱是否被使用
        if(checkMailUsed(param.getMail())){
            throw new ServiceException(ServiceErrorCodeConstants.MAIL_USED);
        }
    }

    private boolean checkMailUsed(String mail) {
        int count = userMapper.countByMail(mail);
        return count>0;
    }
}

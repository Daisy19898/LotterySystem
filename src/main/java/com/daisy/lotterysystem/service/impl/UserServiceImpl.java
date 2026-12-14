package com.daisy.lotterysystem.service.impl;

import cn.hutool.core.lang.hash.Hash;
import cn.hutool.crypto.digest.DigestUtil;
import com.daisy.lotterysystem.common.errorcode.ServiceErrorCodeConstants;
import com.daisy.lotterysystem.common.exception.ServiceException;
import com.daisy.lotterysystem.common.utils.JWTUtil;
import com.daisy.lotterysystem.common.utils.RegexUtil;
import com.daisy.lotterysystem.controller.param.UserLoginParam;
import com.daisy.lotterysystem.controller.param.UserMessageLoginParam;
import com.daisy.lotterysystem.controller.param.UserPasswordLoginParam;
import com.daisy.lotterysystem.controller.param.UserRegisterParam;
import com.daisy.lotterysystem.dao.dataobject.Encrypt;
import com.daisy.lotterysystem.dao.dataobject.UserDO;
import com.daisy.lotterysystem.dao.mapper.UserMapper;
import com.daisy.lotterysystem.service.UserService;
import com.daisy.lotterysystem.service.VerificationCodeService;
import com.daisy.lotterysystem.service.dto.UserDTO;
import com.daisy.lotterysystem.service.dto.UserLoginDTO;
import com.daisy.lotterysystem.service.dto.UserRegisterDTO;
import com.daisy.lotterysystem.service.enums.UserIdentityEnum;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    UserMapper userMapper;
    @Autowired
    private VerificationCodeService verificationCodeService;

    /**
     * 用户注册
     * @param param
     * @return
     */
    @Override
    public UserRegisterDTO register(UserRegisterParam param) {
        // 1. 校验注册信息
        checkRegisterInfo(param);

        // 2. 加密私密数据  -> 构造DAO层
        UserDO userDO = new UserDO();
        userDO.setUserName(param.getName());
        userDO.setEmail(param.getMail());
        userDO.setPhoneNumber(new Encrypt(param.getPhoneNumber()));
        userDO.setIdentity(param.getIdentity());
        if(StringUtils.hasText(param.getPassword())){
            userDO.setPassword(DigestUtil.sha256Hex(param.getPassword()));
        }

        // 3. 保存数据
        userMapper.insert(userDO);

        // 4. 构造返回
        UserRegisterDTO userRegisterDTO = new UserRegisterDTO();
        userRegisterDTO.setUserId(userDO.getId());
        return userRegisterDTO;
    }


    /**
     * 用户登录
     * @param param
     * @return
     */
    @Override
    public UserLoginDTO login(UserLoginParam param) {
        UserLoginDTO userLoginDTO;
        //类型检查，类型转换 java14及以上
        if(param instanceof UserPasswordLoginParam passwordLoginParam){
            //密码登录
            userLoginDTO = loginByPassword(passwordLoginParam);
        }else if(param instanceof UserMessageLoginParam messageLoginParam){
            //验证码登录
            userLoginDTO = loginByMessage(messageLoginParam);
        }else{
            throw new ServiceException(ServiceErrorCodeConstants.LOGIN_INFO_NOT_EXIST);
        }
        return userLoginDTO;
    }

    @Override
    public List<UserDTO> findUserInfo(UserIdentityEnum identity) {
        String identityString = null==identity?null:identity.name();

        //查表
        List<UserDO> userDOList = userMapper.selectUserListByIdentity(identityString);
        List<UserDTO> userDTOList = userDOList.stream().
                map(userDO->{
                    UserDTO userDTO = new UserDTO();
                    userDTO.setUserId(userDO.getId());
                    userDTO.setUserName(userDO.getUserName());
                    userDTO.setEmail(userDO.getEmail());
                    userDTO.setPhoneNumber(userDO.getPhoneNumber().getValue());
                    userDTO.setIdentity(UserIdentityEnum.forName(userDO.getIdentity()));
                    return userDTO;
                }).collect(Collectors.toList());
        return userDTOList;
    }

    /**
     * 验证码登录
     * @param loginParam
     * @return
     */
    private UserLoginDTO loginByMessage(UserMessageLoginParam loginParam) {
        // 校验邮箱
        if(!RegexUtil.checkMail(loginParam.getLoginName())){
            throw new ServiceException(ServiceErrorCodeConstants.MAIL_ERROR);
        }

        // 获取用户信息
        UserDO userDO = userMapper.selectByMail(loginParam.getLoginName());

        // 用户不存在
        if(null == userDO){
            throw new ServiceException(ServiceErrorCodeConstants.USER_INFO_IS_EMPTY);
        }

        //身份校验不通过
        if(StringUtils.hasText(loginParam.getMandatoryIdentity())
                && !userDO.getIdentity().equalsIgnoreCase(loginParam.getMandatoryIdentity())){
            throw new ServiceException(ServiceErrorCodeConstants.IDENTITY_ERROR);
        }

        // 获取验证码
        String verificationCode = verificationCodeService.getVerification(loginParam.getLoginName());

        // 验证码校验不通过
        if(!verificationCode.equals(loginParam.getVerificationCode())){//防止空指针异常
            throw new ServiceException(ServiceErrorCodeConstants.VERIFICATION_CODE_ERROR);
        }

        Map<String,Object> claim = new HashMap<>();
        claim.put("id",userDO.getId());
        claim.put("identity",userDO.getIdentity());
        String token = JWTUtil.genJwt(claim);

        UserLoginDTO userLoginDTO = new UserLoginDTO();
        userLoginDTO.setToken(token);
        userLoginDTO.setIdentity(UserIdentityEnum.forName(userDO.getIdentity()));
        return userLoginDTO;
    }

    /**
     * 密码登录
     * @param loginParam
     * @return
     */
    private UserLoginDTO loginByPassword(UserPasswordLoginParam loginParam) {
        UserDO userDO = null;
        if(RegexUtil.checkMail(loginParam.getLoginName())){
            //邮箱登录
            userDO = userMapper.selectByMail(loginParam.getLoginName());
        }else if(RegexUtil.checkMobile(loginParam.getLoginName())){
            //手机号登录
            userDO = userMapper.selectByPhoneNumber(new Encrypt(loginParam.getLoginName()));
        }else{
            throw new ServiceException(ServiceErrorCodeConstants.LOGIN_NOT_EXIST);
        }

        //校验信息

        //用户信息不存在
        if(null == userDO){
            throw new ServiceException(ServiceErrorCodeConstants.USER_INFO_IS_EMPTY);
        }

        //身份校验不通过
        if(StringUtils.hasText(loginParam.getMandatoryIdentity())
                && !userDO.getIdentity().equalsIgnoreCase(loginParam.getMandatoryIdentity())){
            throw new ServiceException(ServiceErrorCodeConstants.IDENTITY_ERROR);
        }

        //密码校验不通过
        if (!StringUtils.hasText(loginParam.getPassword())
                || !DigestUtil.sha256Hex(loginParam.getPassword()).equals(userDO.getPassword())) {
            throw new ServiceException(ServiceErrorCodeConstants.PASSWORD_ERROR);
        }

        //构造返回值
        Map<String,Object> claim = new HashMap<>();
        claim.put("id",userDO.getId());
        claim.put("identity",userDO.getIdentity());
        String token = JWTUtil.genJwt(claim);

        UserLoginDTO userLoginDTO = new UserLoginDTO();
        userLoginDTO.setToken(token);
        userLoginDTO.setIdentity(UserIdentityEnum.forName(userDO.getIdentity()));
        return userLoginDTO;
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

        if(checkPhoneNumberUsed(param.getPhoneNumber())){
            throw new ServiceException(ServiceErrorCodeConstants.PHONE_NUMBER_USED);
        }
    }

    /**
     * 校验手机号是否被使用
     * @param phoneNumber
     * @return
     */
    private boolean checkPhoneNumberUsed(String phoneNumber) {
        int count = userMapper.countByPhoneNumber(new Encrypt(phoneNumber));
        return count>0;
    }

    /**
     * 校验邮箱是否被使用
     * @param mail
     * @return
     */
    private boolean checkMailUsed(String mail) {
        int count = userMapper.countByMail(mail);
        return count>0;
    }
}

package com.daisy.lotterysystem.service.impl;

import com.daisy.lotterysystem.common.errorcode.ServiceErrorCodeConstants;
import com.daisy.lotterysystem.common.exception.ServiceException;
import com.daisy.lotterysystem.common.utils.CaptchaUtil;
import com.daisy.lotterysystem.common.utils.EmailUtil;
import com.daisy.lotterysystem.common.utils.RedisUtil;
import com.daisy.lotterysystem.common.utils.RegexUtil;
import com.daisy.lotterysystem.service.VerificationCodeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class VerificationCodeImpl implements VerificationCodeService {
    //redis中的KEY要标准化，为了区分业务，应该给key定义前缀
    private static final String VERIFICATION_CODE_PREFIX = "verification_code_";
    private static final Long VERIFICATION_CODE_EXPIRE = 60L * 5;

    @Autowired
    private EmailUtil emailUtil;

    @Autowired
    private RedisUtil redisUtil;

    @Override
    public void sendVerificationCode(String mail) {
        // 校验邮箱
        if(!RegexUtil.checkMail(mail)){
            throw new ServiceException(ServiceErrorCodeConstants.MAIL_ERROR);
        }

        // 生成随机验证码
        String code = CaptchaUtil.getCaptcha(4);

        // 发送验证码
        emailUtil.sendEmail(mail,code);


        // 缓存验证码
        redisUtil.set(VERIFICATION_CODE_PREFIX + mail,code,VERIFICATION_CODE_EXPIRE);

    }

    @Override
    public String getVerification(String mail) {
        if(!RegexUtil.checkMail(mail)){
            throw new ServiceException(ServiceErrorCodeConstants.MAIL_ERROR);
        }
        return redisUtil.get(VERIFICATION_CODE_PREFIX + mail);
    }
}

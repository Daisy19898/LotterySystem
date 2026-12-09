package com.daisy.lotterysystem.service;

public interface VerificationCodeService {
    /**
     * 发送验证码
     * @param mail
     */
    void sendVerificationCode(String mail);

    /**
     * 获取验证码
     * @param mail
     * @return
     */
    String getVerification(String mail);
}

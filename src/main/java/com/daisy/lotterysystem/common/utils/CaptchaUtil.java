package com.daisy.lotterysystem.common.utils;

import cn.hutool.captcha.LineCaptcha;
import cn.hutool.captcha.generator.RandomGenerator;

public class CaptchaUtil {
    /**
     * 生成验证码
     * @param length
     * @return
     */
    public static String getCaptcha(int length) {
        RandomGenerator randomGenerator = new RandomGenerator("0123456789", length);
        LineCaptcha lineCaptcha = new LineCaptcha(200, 100);
        lineCaptcha.setGenerator(randomGenerator);
        return lineCaptcha.getCode();
    }
}

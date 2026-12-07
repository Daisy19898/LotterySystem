package com.daisy.lotterysystem;

import com.daisy.lotterysystem.common.utils.EmailUtil;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class EmailTest {

    @Autowired
    private EmailUtil emailUtil;

    @Test
    public void testSendEmail() {
        // 收件邮箱改成自己的
        String to = "1667814616@qq.com";
        String subject = "【抽奖系统】登录验证码";
        String content = "<h3>登录验证码</h3>"
                + "<p>本次验证码：<b style=\"font-size:20px;\">123456</b>，5 分钟内有效。</p>";
        emailUtil.sendEmail(to, subject, content);
    }
}

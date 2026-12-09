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
        String code = "123456";
        emailUtil.sendEmail(to, code);
    }
}

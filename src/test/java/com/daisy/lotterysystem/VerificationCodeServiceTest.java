package com.daisy.lotterysystem;

import com.daisy.lotterysystem.service.VerificationCodeService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class VerificationCodeServiceTest {
    @Autowired
    VerificationCodeService verificationCodeService;

    @Test
    void testSendVerificationCode(){
        verificationCodeService.sendVerificationCode("1667814616@qq.com");

    }

}

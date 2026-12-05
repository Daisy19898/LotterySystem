package com.daisy.lotterysystem;

import cn.hutool.crypto.SecureUtil;
import cn.hutool.crypto.digest.DigestUtil;
import cn.hutool.crypto.symmetric.AES;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.nio.charset.StandardCharsets;

@SpringBootTest
public class EncryptTest {
    // 密码：hash sha236
    @Test
    void sha256 (){
        String encrypt =  DigestUtil.sha256Hex("123456789");
        System.out.println("经过sha256加密后的结果："+encrypt);
        //15e2b0d3c33891ebb0f1ef609ec419420c20e320ce94c65fbc8c3312448eb225

    }


    // 手机号： 对称加密 aes
    @Test
    void aesTest (){
        //密钥：AES 只支持 16/24/32 字节（AES-128/192/256），这里用 16 字节
        byte[] KEY = "1234567890abcdef".getBytes(StandardCharsets.UTF_8);

        //加密
        AES aes = SecureUtil.aes(KEY);
        String encrypt = aes.encryptHex("123456789");
        System.out.println("加密结果："+encrypt);

        //解密
        String decrypt = aes.decryptStr(encrypt, StandardCharsets.UTF_8);
        System.out.println("解密结果："+decrypt);

    }
}

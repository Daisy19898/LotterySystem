package com.daisy.lotterysystem;

import com.daisy.lotterysystem.dao.dataobject.Encrypt;
import com.daisy.lotterysystem.dao.mapper.UserMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class SQLTest {
    @Autowired
    UserMapper userMapper;
    @Test
    void mailCount(){
        int count = userMapper.countByMail("123@qq.com");
        System.out.println("邮箱使用"+count);
    }

    @Test
    void phoneNumberCount(){
        int count = userMapper.countByPhoneNumber(new Encrypt("12345678901"));
        System.out.println("手机号使用:"+count);
    }

}

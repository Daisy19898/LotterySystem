package com.daisy.lotterysystem;

import com.daisy.lotterysystem.common.pojo.CommonResult;
import com.daisy.lotterysystem.common.utils.JacksonUtil;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import tools.jackson.databind.ObjectMapper;

import java.util.List;

@SpringBootTest
public class JacksonTest {



    @Test
    void jacksonTest() {
        ObjectMapper objectMapper = new ObjectMapper();
        CommonResult<String> commonResult = CommonResult.error(500,"系统错误");
        String str;

        // 序列化
        str = objectMapper.writeValueAsString(commonResult);
        System.out.println(str);

        // 反序列化
        CommonResult<String> readResult = objectMapper.readValue(str,CommonResult.class);
        System.out.println(readResult.getCode()+readResult.getMsg());

    }

    @Test
    void jacksonUtilTest() {
        CommonResult<String> result = CommonResult.success("success");
        String str ;
        str = JacksonUtil.writeValueAsString(result);
        System.out.println(str);
        result = JacksonUtil.readValue(str,CommonResult.class);
        System.out.println(result.getCode()+result.getMsg());
    }

}

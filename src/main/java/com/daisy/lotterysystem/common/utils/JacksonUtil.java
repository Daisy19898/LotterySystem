package com.daisy.lotterysystem.common.utils;

import org.springframework.boot.json.JsonParseException;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.JavaType;
import tools.jackson.databind.ObjectMapper;

import java.util.concurrent.Callable;

public class JacksonUtil {
    private JacksonUtil(){}

    public final static  ObjectMapper OBJECT_MAPPER ;

    static {
        OBJECT_MAPPER = new ObjectMapper();
    }

    private static ObjectMapper getObjectMapper() {
        return OBJECT_MAPPER;
    }

    private static <T> T tryParse(Callable<T> parser){
        return tryParse(parser, JacksonException.class);
    }

    private  static <T> T tryParse(Callable<T> parser,Class<? extends Exception> check){
        try {
            return parser.call();
        } catch (Exception e) {
            if(check.isAssignableFrom(e.getClass())){
                throw new JsonParseException(e);
            }
            throw new RuntimeException(e);
        }
    }

    public static String writeValueAsString (Object object){
        return JacksonUtil.tryParse(()->{
            return JacksonUtil.getObjectMapper().writeValueAsString(object);
        });
    }

    public static <T> T readValue(String content, Class<T> valueType){
        return JacksonUtil.tryParse(()->{
            return JacksonUtil.getObjectMapper().readValue(content, valueType);
        });
    }


    // list反序列化
    public static <T> T readListValue(String content,Class<?> paramClasses){
        JavaType javaType = JacksonUtil.getObjectMapper().getTypeFactory()
                .constructCollectionType(java.util.List.class, paramClasses);
        return JacksonUtil.tryParse(()->{
            return JacksonUtil.getObjectMapper().readValue(content, javaType);
        });
    }
}

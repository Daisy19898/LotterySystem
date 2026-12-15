package com.daisy.lotterysystem.common.converter;

import org.springframework.core.ResolvableType;
import org.springframework.http.MediaType;
import org.springframework.http.converter.AbstractJacksonHttpMessageConverter;
import org.springframework.stereotype.Component;
import tools.jackson.databind.json.JsonMapper;

/**
 * 把 multipart 中以 application/octet-stream 发送的 part 按 JSON 反序列化。
 * 仅用于读取，不参与响应写出。
 */
@Component
public class MultipartJackson2HttpMessageConverter extends AbstractJacksonHttpMessageConverter<JsonMapper> {
    public MultipartJackson2HttpMessageConverter(JsonMapper jsonMapper) {
        // 仅支持 application/octet-stream
        super(jsonMapper, MediaType.APPLICATION_OCTET_STREAM);
    }

    @Override
    public boolean canWrite(ResolvableType type, Class<?> clazz, MediaType mediaType) {
        return false;
    }

    @Override
    public boolean canWrite(Class<?> clazz, MediaType mediaType) {
        return false;
    }

    @Override
    protected boolean canWrite(MediaType mediaType) {
        return false;
    }
}

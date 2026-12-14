package com.daisy.lotterysystem.common.interceptor;

import io.jsonwebtoken.Claims;
import com.daisy.lotterysystem.common.utils.JWTUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Slf4j
@Component
public class LoginInterceptor implements HandlerInterceptor {

    /**
     * 预处理，业务之前调用
     * @param request current HTTP request
     * @param response current HTTP response
     * @param handler chosen handler to execute, for type and/or instance evaluation
     * @return
     * @throws Exception
     */
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        //获取请求头
        String userToken = request.getHeader("user_token");
        log.info("获取token："+userToken);
        log.info("获取路径："+request.getRequestURI());

        //令牌解析
        Claims claims = JWTUtil.parseJWT(userToken);
        if (claims != null) {
            return true;
        } else {
            log.info("token解析失败");
            response.setStatus(401);
            return false;
        }
    }
}

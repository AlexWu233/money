package com.example.demo.interceptor;

import com.alibaba.fastjson.JSON;
import com.example.demo.common.Result;
import com.example.demo.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.PrintWriter;

@Slf4j
@Component
public class AuthInterceptor implements HandlerInterceptor {

    @Autowired
    private UserService userService;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String token = request.getHeader("Authorization");

        if (token == null || !token.startsWith("Bearer ")) {
            log.warn("Token不存在或格式错误");
            writeErrorResponse(response, 401, "Token不存在或格式错误");
            return false;
        }

        token = token.substring(7);

        if (!userService.validateToken(token)) {
            log.warn("Token无效或已过期");
            writeErrorResponse(response, 401, "Token无效或已过期");
            return false;
        }

        String username = userService.getUsernameFromToken(token);
        request.setAttribute("currentUser", username);
        log.debug("Token验证通过: username={}", username);

        return true;
    }

    private void writeErrorResponse(HttpServletResponse response, int code, String message) throws Exception {
        response.setContentType("application/json;charset=UTF-8");
        response.setStatus(code);
        PrintWriter writer = response.getWriter();
        writer.write(JSON.toJSONString(Result.error(code, message)));
        writer.flush();
        writer.close();
    }
}

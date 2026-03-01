package com.itszb.handler;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.itszb.model.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@Component
public class AuthenticationEntryPointImpl implements AuthenticationEntryPoint {
    @Resource
    private ObjectMapper objectMapper;

    @Override
    public void commence(HttpServletRequest request, HttpServletResponse response, AuthenticationException authException) throws IOException, ServletException, IOException {
        response.setContentType("application/json;charset=utf-8");
        ResponseEntity responseEntity = new ResponseEntity(HttpStatus.UNAUTHORIZED.value(), "认证失败！");
        String result = objectMapper.writeValueAsString(responseEntity);
        response.getWriter().write(result);
    }
}
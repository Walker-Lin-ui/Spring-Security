package com.itszb.handler;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.itszb.model.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@Component
public class AccessDeniedHandlerImpl implements AccessDeniedHandler {
    @Resource
    private ObjectMapper objectMapper;

    @Override
    public void handle(HttpServletRequest request, HttpServletResponse response, AccessDeniedException accessDeniedException) throws IOException, ServletException, IOException {
        response.setContentType("application/json;charset=utf-8");
        ResponseEntity responseEntity = new ResponseEntity(HttpStatus.FORBIDDEN.value(), "权限不足！");
        String result = objectMapper.writeValueAsString(responseEntity);
        response.getWriter().write(result);
    }
}
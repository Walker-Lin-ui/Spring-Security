package com.itszb.controller;

import com.itszb.model.ResponseEntity;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("user")
public class UserController {
    @Resource
    private AuthenticationManager authenticationManager;

    @Resource
    private RedisTemplate redisTemplate;

    @PostMapping("login")
    public ResponseEntity login(String username, String password) {
        // 封装认证对象
        Authentication authToken = new UsernamePasswordAuthenticationToken(username, password);
        // 调用认证管理对象进行认证
        Authentication authenticate = authenticationManager.authenticate(authToken);

        //认证通过，生成token，保存认证之后返回的Authentication对象
        String token = UUID.randomUUID().toString().replace("-", "");
        redisTemplate.opsForValue().set("T:" + token, authenticate);

        Map result = new HashMap();
        result.put("token", token);

        return new ResponseEntity(HttpStatus.OK.value(), result);
    }
}

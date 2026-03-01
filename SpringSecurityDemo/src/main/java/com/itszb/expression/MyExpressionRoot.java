package com.itszb.expression;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.util.Collection;

@Component("ex")
public class MyExpressionRoot {
    public boolean hasAuthority(String authority){
        //获取身份令牌
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        //获取权限
        Collection<? extends GrantedAuthority> authorities = authentication.getAuthorities();
        //循环判断
        for (GrantedAuthority grantedAuthority : authorities) {
            String role = grantedAuthority.getAuthority();
            if (role.equals(authority)) {
                return true;
            }
        }

        return false;
    }
}
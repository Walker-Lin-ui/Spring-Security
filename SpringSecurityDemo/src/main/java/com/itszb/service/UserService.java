package com.itszb.service;

import com.itszb.mapper.ResourceMapper;
import com.itszb.mapper.UserMapper;
import com.itszb.model.LoginUser;
import com.itszb.model.User;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

@Service
public class UserService implements UserDetailsService {
    @Resource
    private UserMapper userMapper;

    @Resource
    private ResourceMapper resourceMapper;

    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userMapper.getUserByUsername(username);

        if (user == null) {
            throw new RuntimeException("认证失败！");
        }

        // 查询用户的权限信息
        List<SimpleGrantedAuthority> authorities = new ArrayList<>();
        //authorities.add(new SimpleGrantedAuthority("delete"));
        List<String> stringList = resourceMapper.getAuthorities(user.getId());
        for (String s : stringList) {
            authorities.add(new SimpleGrantedAuthority(s));
        }

        //基于角色控制权限
        authorities.add(new SimpleGrantedAuthority("ROLE_admin"));

        return new LoginUser(user, authorities);
    }
}

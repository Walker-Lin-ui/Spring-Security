package com.itszb.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("test")
    public String test() {
        return "Hello SpringSecurity!";
    }

    @DeleteMapping("delete")
    @PreAuthorize("hasAuthority('delete')")
    //只要有其中一个，都可以访问
    //@PreAuthorize("hasAnyAuthority('delete', 'update')")
    // 是否拥有某个角色 在底层判断时加了ROLE_ 前缀
    //@PreAuthorize("hasRole('admin')")
    //只要有其中一个角色，都可以访问
    //@PreAuthorize("hasAnyRole('admin')")
    //自定义权限校验方法
    //@PreAuthorize("@ex.hasAuthority('delete')")
    public String delete() {
        return "删除成功！";
    }
}

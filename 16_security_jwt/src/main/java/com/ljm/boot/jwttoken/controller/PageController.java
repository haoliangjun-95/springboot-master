package com.ljm.boot.jwttoken.controller;

import com.ljm.boot.jwttoken.annotation.IgnoreWebSecurity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * 提供 Thymeleaf 测试页面（登录页、接口测试页）
 */
@Controller
public class PageController {

    @IgnoreWebSecurity
    @GetMapping({"/", "/login"})
    public String loginPage() {
        return "login";
    }

    @IgnoreWebSecurity
    @GetMapping("/dashboard")
    public String dashboard() {
        return "dashboard";
    }
}

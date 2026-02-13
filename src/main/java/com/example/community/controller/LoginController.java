package com.example.community.controller;

import com.example.community.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

// 你已经有全局跨域配置CorsConfig，所以不用加@CrossOrigin
@RestController
@RequestMapping("/api")
public class LoginController {

    @Autowired
    private UserService userService;

    // 接口地址和前端请求完全一致：/api/login/doLogin
    @PostMapping("/login/doLogin")
    public Map<String, Object> login(
            @RequestParam String username,
            @RequestParam String password
    ) {
        // 调用Service层的登录方法，业务逻辑和Controller解耦
        return userService.login(username, password);
    }
}
package com.ljm.boot.swagger.controller;


import com.ljm.boot.swagger.model.HttpResult;
import com.ljm.boot.swagger.model.User;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Tag(name = "登录接口")
public class LoginController {

    @GetMapping("/login")
    @Operation(summary = "登录接口")
    public HttpResult<User> getUserById(
            @Parameter(description = "用户名") @RequestParam(required = false) String username,
            @Parameter(description = "密码", required = true) @RequestParam(required = true) String password) {
        return HttpResult.successResult(new User());
    }

}

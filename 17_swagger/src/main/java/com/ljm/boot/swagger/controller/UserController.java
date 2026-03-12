package com.ljm.boot.swagger.controller;


import com.ljm.boot.swagger.model.HttpResult;
import com.ljm.boot.swagger.model.PageParam;
import com.ljm.boot.swagger.model.User;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@Tag(name = "用户管理相关接口")
@RequestMapping("/user")
public class UserController {

    @PostMapping("/")
    @Operation(summary = "分页查询所有用户")
    public HttpResult<ArrayList<User>> getUserById(@RequestBody PageParam pageParam) {
        return HttpResult.successResult(new ArrayList<User>());
    }

    @GetMapping("/{id}")
    @Operation(summary = "根据id查询用户的接口")
    public HttpResult<User> getUserById(@Parameter(description = "用户id", required = true) @PathVariable Integer id) {
        return HttpResult.successResult(new User());
    }

    @PostMapping("/")
    @Operation(summary = "添加用户的接口")
    public HttpResult addUser(
            @Parameter(description = "用户名", example = "李四") @RequestParam(required = false) String username,
            @Parameter(description = "用户地址", required = true, example = "北京") @RequestParam(required = true) String address) {
        return HttpResult.successResult();
    }

    @PutMapping("/{id}")
    @Operation(summary = "根据id更新用户的接口")
    public HttpResult updateUserById(@RequestBody User user) {
        return HttpResult.successResult();
    }

}

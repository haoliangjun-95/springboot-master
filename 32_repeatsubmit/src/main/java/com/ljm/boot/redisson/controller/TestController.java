package com.ljm.boot.redisson.controller;

import com.ljm.boot.redisson.annotation.RepeatSubmit;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

/**
 * @Description
 * @Author Dominick Li
 * @CreateTime 2022/10/20 10:55
 **/
@RestController
public class TestController {

    /**
     * 测试 间隔时间2秒,2秒后又能重复调用
     */
    @GetMapping("/test/{id}")
    @RepeatSubmit(interval = 2)
    public String test(@PathVariable Integer id) {
        //模拟业务处理休眠1秒
        return "success";
    }

}

package com.ljm.boot.dobbo.consumer.service.impl;

import org.apache.dubbo.config.annotation.DubboReference;
import org.apache.dubbo.config.annotation.DubboService;
import com.ljm.boot.dobbo.consumer.service.OrderService;
import com.ljm.boot.dobbo.pojo.User;
import com.ljm.boot.dobbo.provider.UserService;

/**
 * @Description RPC调用获取用户信息
 **/
@DubboService
public class OrderServiceImpl implements OrderService {

    @DubboReference
    UserService userService;

    @Override
    public User InitOrder(Integer userId) {
        return userService.getUserInfo(userId);
    }
}

package com.ljm.boot.grpc.server;

import com.ljm.boot.dobbo.pojo.User;


/**
 * @Description   服务提供者接口
 **/
public interface UserService {

    User getUserInfo(Integer userId);
}

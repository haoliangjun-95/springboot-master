package com.ljm.boot.retry.service;

import com.ljm.boot.retry.util.JsonResult;

public interface LoginService {

    JsonResult login(String language,String username,String password);

    JsonResult login(String username,String password);

}

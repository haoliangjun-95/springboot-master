package com.ljm.boot.retry.callback;

/**
 * @Description
 * @Author Dominick Li
 * @CreateTime 2024/1/3 22:16
 **/
public class CustomRecoveryException extends Exception{
    public CustomRecoveryException(String error){
        super(error);
    }
}

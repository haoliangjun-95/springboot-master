package com.ljm.boot.lowcode.util;


import com.ljm.boot.lowcode.listen.InitListen;
import com.ljm.boot.lowcode.model.system.SysErrorLog;
import com.ljm.boot.lowcode.repository.system.SysErrorLogRepository;

/**
 * @author Dominick Li
 * @description 把异常信息记录到错误日志表中
 **/
public class ErrorLogUtil {

    private ErrorLogUtil() {

    }

    public static void save(Exception e) {
        SysErrorLogRepository sysErrorLogRepository = SpringUtil.getBean(SysErrorLogRepository.class);
        String className = e.getClass().toString();
        className = className.substring(className.lastIndexOf(".") + 1);
        StackTraceElement[] stackTrace = e.getStackTrace();
        String location = stackTrace.length > 0
                ? stackTrace[0].getFileName() + " lineNumber=" + stackTrace[0].getLineNumber()
                : "unknown";
        SysErrorLog errorLog = new SysErrorLog(className, location, e.toString(), InitListen.getServerIp());
        sysErrorLogRepository.save(errorLog);
    }



}

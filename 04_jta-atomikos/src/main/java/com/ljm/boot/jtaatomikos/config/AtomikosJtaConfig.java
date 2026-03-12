package com.ljm.boot.jtaatomikos.config;

import com.atomikos.icatch.jta.UserTransactionImp;
import com.atomikos.icatch.jta.UserTransactionManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.jta.JtaTransactionManager;

import jakarta.transaction.UserTransaction;

/**
 * 手动配置 Atomikos JTA，规避 Spring Boot 4 下 AtomikosAutoConfiguration 的 bean 命名兼容问题。
 * 使用 transactions-spring-boot3-starter 提供的 Atomikos 依赖，仅排除其自动配置。
 */
@Configuration
public class AtomikosJtaConfig {

    @Bean(initMethod = "init", destroyMethod = "close")
    public UserTransactionManager userTransactionManager() {
        UserTransactionManager manager = new UserTransactionManager();
        manager.setForceShutdown(false);
        return manager;
    }

    @Bean
    public UserTransaction userTransaction() throws Exception {
        UserTransactionImp ut = new UserTransactionImp();
        ut.setTransactionTimeout(300);
        return ut;
    }

    @Bean
    public JtaTransactionManager jtaTransactionManager(UserTransaction userTransaction,
                                                       UserTransactionManager userTransactionManager) {
        return new JtaTransactionManager(userTransaction, userTransactionManager);
    }
}

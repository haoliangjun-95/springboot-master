package com.ljm.boot.shardingsphere;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;

/**
 * 使用 ShardingSphere 管理数据源，需排除 DataSource 自动配置，否则会报 url 未指定。
 */
@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
public class ShardingsphereApplication {

    public static void main(String[] args) {
        SpringApplication.run(ShardingsphereApplication.class, args);
    }

}

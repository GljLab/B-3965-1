package com.mt5.admin;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * MT5 后台管理系统启动类
 */
@SpringBootApplication
@MapperScan("com.mt5.admin.mapper")
public class Mt5AdminApplication {

    public static void main(String[] args) {
        SpringApplication.run(Mt5AdminApplication.class, args);
    }
}

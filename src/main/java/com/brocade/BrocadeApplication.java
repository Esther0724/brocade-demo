package com.brocade;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = "com.brocade") // 【关键】强行指定扫描路径，防止 Controller 没被注册
public class BrocadeApplication {
    public static void main(String[] args) {
        SpringApplication.run(BrocadeApplication.class, args);
    }
}
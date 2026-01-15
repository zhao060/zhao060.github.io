package com.plateful;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 项目启动类
 */
@SpringBootApplication
public class PlatefulApplication {
    public static void main(String[] args) {
        SpringApplication.run(PlatefulApplication.class, args);
        System.out.println("Plateful项目启动成功！访问地址：http://localhost:8080/plateful");
    }
}
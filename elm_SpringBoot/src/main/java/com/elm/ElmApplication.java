package com.elm;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication// 核心注解：包含自动配置、组件扫描、配置注解
@MapperScan("com.elm.mapper")  // 扫描Mapper接口所在包
public class ElmApplication {
    public static void main(String[] args) {
        // 启动SpringBoot应用
        SpringApplication.run(ElmApplication.class, args);
        System.out.println("饿了么后端项目启动成功！访问地址：http://localhost:8080/elm");
    }
}
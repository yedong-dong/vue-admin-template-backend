package com.mystudy.helloworld01;

import org.apache.ibatis.annotations.Mapper;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.CrossOrigin;

@SpringBootApplication
@MapperScan(basePackages = "com.mystudy.helloworld01.mapper")
public class HelloWorld01Application {

    public static void main(String[] args) {
        SpringApplication.run(HelloWorld01Application.class, args);
    }

}

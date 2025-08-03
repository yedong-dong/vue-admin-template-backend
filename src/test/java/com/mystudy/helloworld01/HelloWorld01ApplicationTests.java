package com.mystudy.helloworld01;

import com.mystudy.helloworld01.utils.JwtUtils;
import io.jsonwebtoken.Claims;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.mystudy.helloworld01.entity.User;
import com.mystudy.helloworld01.mapper.UserMapper;

import java.util.HashMap;

@SpringBootTest
class HelloWorld01ApplicationTests {

    @Test
    void contextLoads() {
    }

    @Autowired
    private UserMapper userMapper;

    @Test
    void userMapper() {
        // 可以在这里添加对 userMapper 的测试代码
        // 例如：assertNotNull(userMapper);
        User user = userMapper.selectByEmail("1595579851@qq.com");
        System.out.println(user.toString());
        String email = user.getEmail();
        System.out.println(email);
    }}
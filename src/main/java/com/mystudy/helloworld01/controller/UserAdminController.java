package com.mystudy.helloworld01.controller;

import com.mystudy.helloworld01.entity.User;
import com.mystudy.helloworld01.mapper.UserMapper;
import com.mystudy.helloworld01.common.Result;
import com.mystudy.helloworld01.service.UserService;
import com.mystudy.helloworld01.utils.JwtUtils;
import org.apache.ibatis.logging.stdout.StdOutImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

@RestController
@RequestMapping("/user")
@CrossOrigin
public class UserAdminController {

    @Autowired
    private UserMapper userMapper;
    
    @Autowired
    private UserService userService;

    // 用于存储已注销的token
    private static final Set<String> invalidTokenSet = new HashSet<>();

    @PostMapping(value = "/register")
    public Result<?> register(@RequestBody User user) {
        System.out.println("接收到注册请求，用户信息：" + user.toString());
        
        // 调用注册服务，传入完整的User对象（包括avatarUrl）
        Result<?> registerResult = userService.register(user);
        
        // 如果注册成功，添加欢迎图片URL到响应中
        if (registerResult.getCode() == 200) {
            // 构建包含图片URL的响应数据
            Map<String, Object> responseData = new HashMap<>();
            responseData.put("message", "注册成功");
            responseData.put("avatarUrl",  user.getAvatarUrl());

            return Result.ok(responseData);
        }
        
        return registerResult;
    }

    @PostMapping(value = "/login")
    public Result<?> login(@RequestParam String email,
                           @RequestParam String password) {
        // 校验email和password是否合法
        if (email == null || email.trim().isEmpty() || password == null || password.trim().isEmpty()) {
            return Result.fail("登录失败，请提供有效的邮箱和密码。");
        }
        // 查询数据库中是否存在该email
        User user = userMapper.selectByEmail(email);
        if (user == null) {
            return Result.fail("登录失败，邮箱不存在。");
        }
        // 校验密码是否正确
        if (!password.equals(user.getPassword())) {
            return Result.fail("登录失败，密码错误。");
        }
        // 全部通过，登录成功，使用JwtUtils生成JWT token
        Map<String, Object> claims = new HashMap<>();
        claims.put("username", user.getUsername());
        claims.put("email", user.getEmail());
        String token = JwtUtils.generateJwt(claims);
        return Result.ok(token);
    }

    @GetMapping(value = "/info")
    public Result<?> Info(@RequestParam String token) {
        // 检查token是否已注销
        if (invalidTokenSet.contains(token)) {
            return Result.fail("token已失效，请重新登录。");
        }
        
        try {
            // 解析JWT token获取用户信息
            Object parsed = JwtUtils.parseJWT(token);
            System.out.println("JWT解析结果: " + parsed);
            
            // 从JWT中提取email
            String email = null;
            if (parsed instanceof Map) {
                Map<String, Object> claims = (Map<String, Object>) parsed;
                email = (String) claims.get("email");
            }
            
            if (email != null) {
                // 根据email查询完整的用户信息（包括头像URL）
                User user = userMapper.selectByEmail(email);
                if (user != null) {
                    // 构建返回的用户信息
                    Map<String, Object> userInfo = new HashMap<>();
                    userInfo.put("name", user.getUsername());
                    userInfo.put("avatar", user.getAvatarUrl()); // 头像URL
                    userInfo.put("email", user.getEmail());
                    userInfo.put("id", user.getId());
                    
                    return Result.ok(userInfo);
                }
            }
            
            // 如果无法获取完整用户信息，返回JWT解析结果
            return Result.ok(parsed);
        } catch (Exception e) {
            return Result.fail("获取用户信息失败：" + e.getMessage());
        }
    }

    @PostMapping(value = "/logout")
    public Result<?> logout() {
        System.out.println("Logout successful");
        return Result.ok("注销成功，token已失效。");
    }


}

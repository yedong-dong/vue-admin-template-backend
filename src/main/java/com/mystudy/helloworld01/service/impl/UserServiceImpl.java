package com.mystudy.helloworld01.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mystudy.helloworld01.entity.User;
import com.mystudy.helloworld01.service.UserService;
import com.mystudy.helloworld01.mapper.UserMapper;
import com.mystudy.helloworld01.common.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

/**
* @author 86182
* @description 针对表【user】的数据库操作Service实现
* @createDate 2025-07-30 22:25:17
*/
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User>
    implements UserService{
    @Autowired
    UserMapper userMapper;

    @Override
    public Result<?> register(User user) {
        // 参数验证
        if (user == null) {
            return Result.fail("用户信息不能为空");
        }
        
        if (!StringUtils.hasText(user.getEmail())) {
            return Result.fail("邮箱不能为空");
        }
        
        if (!StringUtils.hasText(user.getUsername())) {
            return Result.fail("用户名不能为空");
        }
        
        if (!StringUtils.hasText(user.getPassword())) {
            return Result.fail("密码不能为空");
        }
        
        // 邮箱格式验证（简单验证）
        if (!user.getEmail().matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            return Result.fail("邮箱格式不正确");
        }
        
        // 密码长度验证
        if (user.getPassword().length() < 6) {
            return Result.fail("密码长度不能少于6位");
        }
        
        // 检查邮箱是否已存在
        User existingUser = this.baseMapper.selectByEmail(user.getEmail());
        if (existingUser != null) {
            return Result.fail("该邮箱已被注册");
        }
        
        // this.save(user) 是 ServiceImpl<UserMapper, User> 提供的方法，用于将 user 对象插入到数据库中
        // 具体来说，ServiceImpl 继承了 MyBatis-Plus 的 IService 接口，save 方法会调用底层的 UserMapper.insert(user)
        // 返回 true 表示插入成功，false 表示插入失败
        try {
            Integer success = userMapper.insertUser(user);
            if (success==1) {
                return Result.ok("注册成功");
            } else {
                return Result.fail("注册失败，请稍后重试");
            }
        } catch (Exception e) {
            return Result.fail("注册失败：" + e.getMessage());
        }
    }

}





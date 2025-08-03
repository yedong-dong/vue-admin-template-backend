package com.mystudy.helloworld01.service;

import com.mystudy.helloworld01.entity.User;
import com.mystudy.helloworld01.common.Result;
import com.baomidou.mybatisplus.extension.service.IService;

/**
* @author 86182
* @description 针对表【user】的数据库操作Service
* @createDate 2025-07-30 22:25:17
*/
public interface UserService extends IService<User> {
    
    /**
     * 用户注册
     * @param user 用户信息
     * @return 注册结果
     */
    Result<?> register(User user);

}

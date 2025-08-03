package com.mystudy.helloworld01.mapper;

import com.mystudy.helloworld01.entity.User;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

/**
* @author 86182
* @description 针对表【user】的数据库操作Mapper
* @createDate 2025-07-30 22:25:17
* @Entity com.mystudy.helloworld01.entity.User
*/
@Mapper
public interface UserMapper extends BaseMapper<User> {
    
    @Select("SELECT * FROM user WHERE email = #{email}")
    User selectByEmail(String email);

    // 该方法可以正常插入数据，包括avatarUrl字段
    // 注意：方法名建议使用小写开头（insertUser），以符合Java命名规范。
    @Insert("INSERT INTO user(email,username,password,avatar_url) VALUES(#{email},#{username},#{password},#{avatarUrl})")
    Integer insertUser(User user);

}





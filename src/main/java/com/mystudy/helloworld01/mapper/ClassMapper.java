package com.mystudy.helloworld01.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.mystudy.helloworld01.entity.Class;
import com.mystudy.helloworld01.entity.User;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface ClassMapper extends BaseMapper<Class> {


    @Select("select * from class where stu_id = #{id}")
    List<Class> selectById1(Integer id);


    @Select("select * from class")
    @Results({
            @Result(property = "id", column = "id"),
            @Result(property = "className", column = "class_name"),
            @Result(property = "stuId", column = "stu_id"),
            @Result(property = "userList", column = "stu_id",javaType = List.class,
                    many = @Many(select = "com.mystudy.helloworld01.mapper.UserMapper.selectById2"))
    })
    List<Class> selectAllClassAndUser();
}

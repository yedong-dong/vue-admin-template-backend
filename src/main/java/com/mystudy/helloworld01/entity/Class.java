package com.mystudy.helloworld01.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("class")
public class Class {
    private Integer id;
    private String className;
    private Integer stuId;

    @TableField(exist = false)
    private List<User> userList;
}

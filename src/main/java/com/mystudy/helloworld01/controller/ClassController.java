package com.mystudy.helloworld01.controller;

import com.mystudy.helloworld01.entity.Class;
import com.mystudy.helloworld01.mapper.ClassMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@CrossOrigin
public class ClassController {

    @Autowired
    private ClassMapper classMapper;

    @GetMapping("/class")
    public List<Class> findAll(){
        return classMapper.selectAllClassAndUser();
    }

}

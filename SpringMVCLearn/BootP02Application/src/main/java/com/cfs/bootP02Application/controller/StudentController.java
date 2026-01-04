package com.cfs.bootP02Application.controller;

import com.cfs.bootP02Application.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {

    @Autowired
     StudentService studentService;
    @GetMapping("/welcome")
    public String fetchData(){
        return studentService.getData();
    }
}

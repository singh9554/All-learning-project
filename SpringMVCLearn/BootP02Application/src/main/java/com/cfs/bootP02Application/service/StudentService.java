package com.cfs.bootP02Application.service;

import com.cfs.bootP02Application.repository.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    @Autowired
    StudentRepo studentRepo;
    public String getData(){
        return studentRepo.StudentData();
    }
}

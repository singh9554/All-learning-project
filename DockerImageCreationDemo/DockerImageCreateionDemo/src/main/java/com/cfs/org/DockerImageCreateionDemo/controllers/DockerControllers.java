package com.cfs.org.DockerImageCreateionDemo.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/welcome")
public class DockerControllers {

    @GetMapping
    public String welcome(){
        return "Welcome to Docker";
    }

}

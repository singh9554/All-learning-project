package com.cfs.CSRF.Security.Controllers;
import java.util.*;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class UserController {

    @GetMapping("/public")
    public String publicMethod(){
        return "This is public Method";
    }


    @PostMapping("/addUser")
    public String addUser(){

        return "User has been added";
    }
}

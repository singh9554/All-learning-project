package com.cfs.RoleBasedAuthentication.Controller;

import com.cfs.RoleBasedAuthentication.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class UserController {

    @Autowired
    UserService service;
    @GetMapping("/balance")
    public String getBalance(){

        return service.getBalance();
    }

    @GetMapping("/close")
    public String close(){

        return service.close();
    }
    @GetMapping("/about")
    public String about(){
        return "This is all about us";
    }
}

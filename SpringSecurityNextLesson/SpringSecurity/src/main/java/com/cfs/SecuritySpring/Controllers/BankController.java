package com.cfs.SecuritySpring.Controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@Controller
@RestController
public class BankController {

    @GetMapping("/contactUs")
    public String contactUs(){
        return "Hi Please contact us at +91785466255";
    }

    @GetMapping("/about")
    public String about(){
        return "We are the World class Company";
    }
    @GetMapping("/transfer")
    public String transfer(){
        return "The money got transfer";
    }
    @GetMapping("/admin")
    public String admin(){
        return "You are authorized";
    }

}

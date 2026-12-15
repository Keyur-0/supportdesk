package com.supportdesk;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController{

    @GetMapping("/")
    public String Hello(){
        return "Welcome to AI SupportDesk!";
    }
}

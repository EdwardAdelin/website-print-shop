package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Controller
public class AuthController {

    @GetMapping("/")
    public String showPage() {
        return "authPage";
    }

//    @GetMapping("/")
//    public String welcomeMessage(@RequestParam(value = "user-name", defaultValue = "World") String name){
//        return String.format("Welcome to %s", name);
//    }

}

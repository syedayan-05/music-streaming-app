package com.music_app.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class UserController {
    @PostMapping("/register")
    public String registerUser(){
        return "User Registration api - under construction";
    }

    @PostMapping("/login")
    public String loginUser(){
        return "user login api --- under construction";
    }
}

package com.example.webclientdemo.controller;

import com.example.webclientdemo.service.UserService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/user/")
    public String fetchUser(){
        return userService.getUser();
    }
}

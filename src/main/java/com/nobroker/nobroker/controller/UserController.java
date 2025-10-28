package com.nobroker.nobroker.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class UserController {

    @GetMapping("/signup-login")
    public String login(){
        return "signup-login";
    }
}

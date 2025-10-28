package com.nobroker.nobroker.controller;

import com.nobroker.nobroker.entity.Property;
import com.nobroker.nobroker.service.PropertyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class UserController {

    @Autowired
    private PropertyService propertyService;

    @GetMapping("/signup-login")
    public String login(){
        return "signup-login";
    }

    @GetMapping("/my-posts")
    public String myPosts(Model model){
        List<Property> properties = propertyService.getProperties();
        model.addAttribute("properties", properties);
        return "my-posts";
    }
}

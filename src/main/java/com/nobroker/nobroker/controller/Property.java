package com.nobroker.nobroker.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class Property {

    @GetMapping("/property/rent")
    public String residentialRent(){
        return "residential-rent";
    }

    @GetMapping("/property/sale")
    public String residentialSale(){
        return "residential-sale";
    }

    @GetMapping("/property/flatmates")
    public String residentialFlatmates(){
        return "residential-flatmates";
    }
}

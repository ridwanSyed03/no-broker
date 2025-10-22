package com.nobroker.nobroker.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class PropertyController {

    @GetMapping("/post-property")
    public String showPropertyPage() {
        return "property-type";
    }

    @PostMapping("/post-property")
    public String postPropertyStart(
            @RequestParam("city") String city,
            @RequestParam("propertyType") String propertyType,
            @RequestParam("category") String category,
            Model model) {

        model.addAttribute("city", city);
        model.addAttribute("propertyType", propertyType);
        model.addAttribute("category", category);
        
        if(propertyType.equals("Residential") && category.equals("Rent")){
            return "residential-rent";
        }
        else if(propertyType.equals("Residential") && category.equals("Resale")){
            return "residential-sale";
        } else{
            return "residential-flatmates";
        }
    }

    @GetMapping("/commercial/buy")
    public String sample(){
        return "commercial-buy";
    }

    @GetMapping("/landplot")
    public String just(){
        return "land-plot";
    }

    @GetMapping("/pg")
    public String pg(){
        return "pg-rent";
    }
}

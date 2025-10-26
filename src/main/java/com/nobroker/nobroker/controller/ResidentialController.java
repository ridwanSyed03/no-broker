package com.nobroker.nobroker.controller;

import com.nobroker.nobroker.entity.Property;
import com.nobroker.nobroker.service.PropertyService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class ResidentialController {
    private final PropertyService propertyService;

    public ResidentialController(PropertyService propertyService) {
        this.propertyService = propertyService;
    }

    @GetMapping("/residential-rent-details/{propertyId}")
    public String getCommercialDetails(@PathVariable Long propertyId, Model model){
        Property property = propertyService.getResidentialDetailsById(propertyId);
        System.out.println(property);
        model.addAttribute("property",property);
        return "residential-rent-details";
    }
}

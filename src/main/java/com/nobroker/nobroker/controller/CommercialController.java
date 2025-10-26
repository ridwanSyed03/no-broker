package com.nobroker.nobroker.controller;

import com.nobroker.nobroker.entity.Property;
import com.nobroker.nobroker.service.PropertyService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class CommercialController {
    private final PropertyService propertyService;

    public CommercialController(PropertyService propertyService) {
        this.propertyService = propertyService;
    }

    @GetMapping("/commercial-rent-details/{propertyId}")
    public String getCommercialDetails(@PathVariable Long propertyId, Model model){
        Property property = propertyService.getCommercialDetailsById(propertyId);
        model.addAttribute("property",property);
        return "commercial-rent-details";
    }
}

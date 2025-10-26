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
    public String getResidentialRentDetails(@PathVariable Long propertyId, Model model){
        Property property = propertyService.getResidentialDetailsById(propertyId);
        model.addAttribute("property",property);
        return "residential-rent-details";
    }

    @GetMapping("/residential-sale-details/{propertyId}")
    public String getResidentialSaleDetails(@PathVariable Long propertyId, Model model) {
        Property property = propertyService.getResidentialDetailsById(propertyId);
        model.addAttribute("property", property);
        return "residential-sale-details";
    }

    @GetMapping("/residential-pg-details/{propertyId}")
    public String getResidentialPgDetails(@PathVariable Long propertyId, Model model){
        Property property = propertyService.getResidentialDetailsById(propertyId);
        model.addAttribute("property", property);
        return "residential-pg-details";
    }

    @GetMapping("/residential-plot-details/{propertyId}")
    public String getResidentialPlotDetails(@PathVariable Long propertyId, Model model){
        Property property = propertyService.getResidentialDetailsById(propertyId);
        model.addAttribute("property", property);
        return "residential-plot-details";
    }
}

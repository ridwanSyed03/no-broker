package com.nobroker.nobroker.controller;

import com.nobroker.nobroker.entity.Amenities;
import com.nobroker.nobroker.entity.Property;
import com.nobroker.nobroker.service.PropertyService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class PropertyController {
    private final PropertyService propertyService;

    public PropertyController(PropertyService propertyService) {
        this.propertyService = propertyService;
    }

    @GetMapping("/")
    public String indexPage(){
        return "index";
    }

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

        Property property=new Property();
        property.setCity(city);
        property.setPropertyCategory(propertyType);
        property.setPropertyAd(category);

        model.addAttribute("city", city);
        model.addAttribute("propertyType", propertyType);
        model.addAttribute("category", category);
        model.addAttribute("property", property);
        model.addAttribute("amenities",new Amenities());
        
        if(propertyType.equals("Residential") && category.equals("Rent")){
            return "residential-rent";
        }
        else if(propertyType.equals("Residential") && category.equals("Resale")){
            return "residential-sale";
        }
        else if(propertyType.equals("Residential")&&category.equals("PG/Hostel")){
            return "pg-rent";
        }
        else if(propertyType.equals("Residential")&&category.equals("Flatmates")){
            return "residential-flatmates";
        }
        else if(propertyType.equals("Commercial")){
            return "commercial-buy-sale";
        }
        else{
            return "land-plot";
        }
    }

    @PostMapping("/property/save")
    public String savePost(@ModelAttribute Property property, @ModelAttribute Amenities amenities) {
        amenities.setProperty(property);
        property.setAmenities(amenities);

        propertyService.saveProperty(property);
        return "redirect:/post-property";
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

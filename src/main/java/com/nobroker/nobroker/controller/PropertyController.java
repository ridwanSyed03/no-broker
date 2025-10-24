package com.nobroker.nobroker.controller;

import com.nobroker.nobroker.entity.Amenities;
import com.nobroker.nobroker.entity.Location;
import com.nobroker.nobroker.entity.Photo;
import com.nobroker.nobroker.entity.Property;
import com.nobroker.nobroker.service.PhotoService;
import com.nobroker.nobroker.service.PropertyService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Controller
public class PropertyController {
    private final PropertyService propertyService;
    private final PhotoService photoService;

    public PropertyController(PropertyService propertyService, PhotoService photoService) {
        this.propertyService = propertyService;
        this.photoService = photoService;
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
        Location location=new Location();
        location.setCity(city);
        property.setLocation(location);
        property.setPropertyCategory(propertyType);
        property.setPropertyAd(category);

        model.addAttribute("city", city);
        model.addAttribute("propertyType", propertyType);
        model.addAttribute("category", category);
        model.addAttribute("property", property);
        model.addAttribute("amenities",new Amenities());
        model.addAttribute("photos", new Photo());
        model.addAttribute("location",location);

        System.out.println(propertyType+" "+category);
        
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
        else if(propertyType.equals("Commercial")&&category.equals("Rent")){
            return "commercial-rent";
        }
        else if(propertyType.equals("Commercial")&&category.equals("Resale")){
            return "commercial-sale";
        }
        else{
            return "land-plot";
        }
    }

    @PostMapping("/property/save")
    public String savePost(
            @ModelAttribute Property property,
            @ModelAttribute Amenities amenities,
            @RequestParam("propertyImages") List<MultipartFile> propertyImages) {

        amenities.setProperty(property);
        property.setAmenities(amenities);

        Property savedProperty=propertyService.saveProperty(property);

        if (propertyImages != null && !propertyImages.isEmpty()) {
            photoService.uploadPhotos(propertyImages, savedProperty);
        }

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

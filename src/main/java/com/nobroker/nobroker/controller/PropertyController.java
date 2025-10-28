package com.nobroker.nobroker.controller;

import com.nobroker.nobroker.dto.*;
import com.nobroker.nobroker.entity.*;
import com.nobroker.nobroker.service.PhotoService;
import com.nobroker.nobroker.service.PropertyService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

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
    public String showHomePage(Model model) {
        model.addAttribute("searchRequestDto", new SearchRequestDto());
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

        Property property = new Property();
        Location location = new Location();
        location.setCity(city);
        property.setLocation(location);
        property.setPgAmenities(new PGAmenities());
        property.setLandAmenities(new LandAmenities());
        property.setFlatMateAmenities(new FlatMateAmenities());
        property.setPropertyCategory(propertyType);
        if (property.getPropertyAd() == null) property.setPropertyAd(category);

        model.addAttribute("city", city);
        model.addAttribute("propertyType", propertyType);
        model.addAttribute("category", category);
        model.addAttribute("property", property);
        model.addAttribute("photos", new Photo());
        model.addAttribute("location", location);

        System.out.println(propertyType + " " + category);

        if (propertyType.equals("Residential") && category.equals("Rent")) {
            return "residential-rent";
        } else if (propertyType.equals("Residential") && category.equals("Resale")) {
            return "residential-sale";
        } else if (propertyType.equals("Residential") && category.equals("PG/Hostel")) {
            return "pg-rent";
        } else if (propertyType.equals("Residential") && category.equals("Flatmates")) {
            return "residential-flatmates";
        } else if (propertyType.equals("Commercial") && category.equals("Rent")) {
            return "commercial-rent";
        } else if (propertyType.equals("Commercial") && category.equals("Resale")) {
            return "commercial-sale";
        } else {
            return "land-plot";
        }
    }

    @PostMapping("/property/save")
    public String savePost(
            @ModelAttribute Property property,
            @RequestParam("propertyImages") List<MultipartFile> propertyImages) {

        Property savedProperty = propertyService.saveProperty(property);

        if (propertyImages != null && !propertyImages.isEmpty()) {
            photoService.uploadPhotos(propertyImages, savedProperty);
        }

        return "redirect:/post-property";
    }

    @GetMapping("/property/rent")
    public String getRentList(@ModelAttribute("filters") ResidentialRequestDto residentialRequestDto, Model model) {
        List<Property> properties = propertyService.fetchResidentialList(residentialRequestDto, "Rent");
        model.addAttribute("properties", properties);
        model.addAttribute("filters", residentialRequestDto);
        model.addAttribute("currentPage", "rent");
        return "residential-rent-list";
    }

    @GetMapping("/property/sale")
    public String getSaleList(@ModelAttribute("filters") ResidentialRequestDto residentialRequestDto, Model model) {
        List<Property> properties = propertyService.fetchResidentialList(residentialRequestDto, "Resale");
        model.addAttribute("properties", properties);
        model.addAttribute("filters", residentialRequestDto);
        model.addAttribute("currentPage", "buy");
        return "residential-sale-list";
    }

    @GetMapping("/property/pg")
    public String getPgList(@ModelAttribute("selectedFilters") PgRequestDto pgRequestDto, Model model) {
        List<Property> properties = propertyService.fetchPgList(pgRequestDto);
        model.addAttribute("properties", properties);
        model.addAttribute("selectedFilters", pgRequestDto);
        model.addAttribute("currentPage", "pg");
        return "residential-pg-list";
    }

    @GetMapping("/property/flatmate")
    public String getFlatmateList(@ModelAttribute FlatmateRequestDto flatmateRequestDto, Model model) {
        List<Property> properties = propertyService.fetchFlatmateList(flatmateRequestDto);
        model.addAttribute("properties", properties);
        model.addAttribute("selectedFilters", flatmateRequestDto);
        model.addAttribute("currentPage", "flatmates");
        return "residential-flatmates-list";
    }

    @GetMapping("/property/plot")
    public String getPlotList(@ModelAttribute("selectedFilters") LandPlotRequestDto landPlotRequestDto, Model model) {
        List<Property> properties = propertyService.fetchLandPlotList(landPlotRequestDto);
        model.addAttribute("properties", properties);
        model.addAttribute("selectedFilters", landPlotRequestDto);
        model.addAttribute("currentPage", "plot");
        return "residential-plot-list";
    }

    @GetMapping("/property/commercial/rent")
    public String getCommercialRentList(@ModelAttribute("selectedFilters") CommercialRequestDto commercialRequestDto, Model model) {
        List<Property> properties = propertyService.fetchCommercialList(commercialRequestDto, "Rent");
        model.addAttribute("properties", properties);
        model.addAttribute("selectedFilters", commercialRequestDto);
        model.addAttribute("currentPage", "commercial-rent");
        return "commercial-rent-list";
    }

    @GetMapping("/property/commercial/buy")
    public String getCommercialBuyList(@ModelAttribute("selectedFilters") CommercialRequestDto commercialRequestDto, Model model) {
        List<Property> properties = propertyService.fetchCommercialList(commercialRequestDto, "Resale");
        model.addAttribute("properties", properties);
        model.addAttribute("selectedFilters", commercialRequestDto);
        model.addAttribute("currentPage", "commercial-buy");
        return "commercial-buy-list";
    }

    @GetMapping("/search")
    public String searchRecord(@ModelAttribute SearchRequestDto searchRequestDto, Model model, RedirectAttributes redirectAttributes) {
        String screen = propertyService.fetchSearchScreen(searchRequestDto, model);
        Object filters = model.getAttribute("filters");
        if (filters != null) {
            redirectAttributes.addFlashAttribute("filters", filters);
        }
        Object selectedFilters = model.getAttribute("selectedFilters");
        if (selectedFilters != null) {
            redirectAttributes.addFlashAttribute("selectedFilters", selectedFilters);
        }
        return "redirect:/" + screen;
    }

    @GetMapping("/navigate")
    public String navigate(@RequestParam("navType") String navType,
                           @RequestParam("city") String city,
                           RedirectAttributes redirectAttributes) {
        System.out.println("navigate: Received navType=" + navType);
        ResidentialRequestDto residentialRequestDto = new ResidentialRequestDto();
        CommercialRequestDto commercialRequestDto = new CommercialRequestDto();
        residentialRequestDto.setCity(city);
        commercialRequestDto.setCity(city);

        switch (navType.toLowerCase()) {
            case "rent":
                redirectAttributes.addFlashAttribute("filters", residentialRequestDto);
                System.out.println("navigate: Redirecting to /property/rent");
                return "redirect:/property/rent";
            case "buy":
                redirectAttributes.addFlashAttribute("filters", residentialRequestDto);
                System.out.println("navigate: Redirecting to /property/sale");
                return "redirect:/property/sale";
            case "pg":
                PgRequestDto pgRequestDto = new PgRequestDto();
                pgRequestDto.setCity(city);
                redirectAttributes.addFlashAttribute("selectedFilters", pgRequestDto);
                System.out.println("navigate: Redirecting to /property/pg");
                return "redirect:/property/pg";
            case "flatmates":
                FlatmateRequestDto flatmateRequestDto = new FlatmateRequestDto();
                flatmateRequestDto.setCity(city);
                redirectAttributes.addFlashAttribute("selectedFilters", flatmateRequestDto);
                System.out.println("navigate: Redirecting to /property/pg");
                return "redirect:/property/flatmate";
            case "plot":
                LandPlotRequestDto landPlotRequestDto = new LandPlotRequestDto();
                landPlotRequestDto.setCity(city);
                redirectAttributes.addFlashAttribute("selectedFilters", landPlotRequestDto);
                System.out.println("navigate: Redirecting to /property/plot");
                return "redirect:/property/plot";
            case "commercial-rent":
                redirectAttributes.addFlashAttribute("selectedFilters", commercialRequestDto);
                System.out.println("navigate: Redirecting to /property/commercial/rent");
                return "redirect:/property/commercial/rent";
            case "commercial-buy":
                redirectAttributes.addFlashAttribute("selectedFilters", commercialRequestDto);
                System.out.println("navigate: Redirecting to /property/commercial/buy");
                return "redirect:/property/commercial/buy";
            default:
                System.out.println("navigate: Invalid navType, redirecting to /property/rent");
                return "redirect:/property/rent";
        }
    }

    @GetMapping("/preview/{propertyId}")
    public String preview(@PathVariable Long propertyId, Model model){
        Property property = propertyService.getPropertyById(propertyId);
        String propertyCategory = property.getPropertyCategory();
        String propertyAd = property.getPropertyAd();

        if (propertyCategory.equals("Commercial") && (propertyAd.equals("Rent") || propertyAd.equals("Resale"))){
            return "redirect:/commercial-details/"+propertyId;
        } else if(propertyCategory.equals("Residential")){
            return switch (propertyAd) {
                case "Rent" -> "redirect:/residential-rent-details/" + propertyId;
                case "Resale" -> "redirect:/residential-sale-details/" + propertyId;
                case "PG/Hostel" -> "redirect:/residential-pg-details/" + propertyId;
                default -> "redirect:/residential-plot-details/" + propertyId;
            };
        }

        return "redirect:/my-posts";
    }

    @GetMapping("/property/edit/{propertyId}")
    public String propertyEdit(@PathVariable Long propertyId, Model model){
        Property property = propertyService.getPropertyById(propertyId);
        String propertyCategory = property.getPropertyCategory();
        String propertyAd = property.getPropertyAd();

        model.addAttribute("property", property);

        if (propertyCategory.equals("Residential") && propertyAd.equals("Rent")) {
            return "residential-rent";
        } else if (propertyCategory.equals("Residential") && propertyAd.equals("Resale")) {
            return "residential-sale";
        } else if (propertyCategory.equals("Residential") && propertyAd.equals("PG/Hostel")) {
            return "pg-rent";
        } else if (propertyCategory.equals("Residential") && propertyAd.equals("Flatmates")) {
            return "residential-flatmates";
        } else if (propertyCategory.equals("Commercial") && propertyAd.equals("Rent")) {
            return "commercial-rent";
        } else if (propertyCategory.equals("Commercial") && propertyAd.equals("Resale")) {
            return "commercial-sale";
        } else {
            return "land-plot";
        }
    }

    @PostMapping("/property/delete/{propertyId}")
    public String propertyDelete(@PathVariable Long propertyId){
        propertyService.deleteProperty(propertyId);
        return "redirect:/my-posts";
    }
}
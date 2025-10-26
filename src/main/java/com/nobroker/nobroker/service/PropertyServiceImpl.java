package com.nobroker.nobroker.service;

import com.nobroker.nobroker.dto.CommercialRequestDto;
import com.nobroker.nobroker.dto.LandPlotRequestDto;
import com.nobroker.nobroker.dto.ResidentialRequestDto;
import com.nobroker.nobroker.dto.SearchRequestDto;
import com.nobroker.nobroker.entity.Property;
import com.nobroker.nobroker.repository.PropertyRepository;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PropertyServiceImpl implements PropertyService{
    private final PropertyRepository propertyRepository;

    public PropertyServiceImpl(PropertyRepository propertyRepository) {
        this.propertyRepository = propertyRepository;
    }

    @Override
    public Property saveProperty(Property property) {
        return propertyRepository.save(property);
    }

    @Override
    public List<Property> fetchCommercialList(CommercialRequestDto commercialRequestDto, String propertyAd) {
        List<String> locations = commercialRequestDto.getLocation();

        if (commercialRequestDto.getFurnishing() != null && commercialRequestDto.getFurnishing().isEmpty()) {
            commercialRequestDto.setFurnishing(null);
        }
        if (commercialRequestDto.getParking() != null && commercialRequestDto.getParking().isEmpty()) {
            commercialRequestDto.setParking(null);
        }
        if (locations != null && locations.isEmpty()) {
            commercialRequestDto.setLocation(null);
        } else if (locations != null) {
            commercialRequestDto.setLocation(
                    locations.stream()
                            .filter(loc -> loc != null)
                            .map(String::toLowerCase)
                            .collect(Collectors.toList())
            );
        }
        return propertyRepository.fetchCommercialRentList(
                commercialRequestDto.getCity(),
                commercialRequestDto.getMinRent(),
                commercialRequestDto.getMaxRent(),
                commercialRequestDto.getMinArea(),
                commercialRequestDto.getMaxArea(),
                commercialRequestDto.getFurnishing(),
                commercialRequestDto.getParking(),
                commercialRequestDto.getLocation(),
                propertyAd
        );
    }

    @Override
    public List<Property> fetchResidentialList(ResidentialRequestDto residentialRequestDto, String type) {
        List<String> locations = residentialRequestDto.getLocation();
        if (locations != null && locations.isEmpty()) {
            residentialRequestDto.setLocation(null);
        } else if (locations != null) {
            residentialRequestDto.setLocation(
                    locations.stream()
                            .filter(loc -> loc != null)
                            .map(String::toLowerCase)
                            .collect(Collectors.toList())
            );
        }
        return propertyRepository.fetchResidentialList(
                residentialRequestDto.getCity(),
                residentialRequestDto.getLocation(),
                residentialRequestDto.getBhkTypes(),
                residentialRequestDto.getMinRent(),
                residentialRequestDto.getMaxRent(),
                residentialRequestDto.getLeaseType(),
                residentialRequestDto.getBuildingType(),
                residentialRequestDto.getFurnishing(),
                residentialRequestDto.getParking(),
                type
        );
    }

    @Override
    public List<Property> fetchSaleList() {
        return propertyRepository.findAll();
    }

    @Override
    public Property getCommercialDetailsById(Long propertyId) {
        return propertyRepository.findById(propertyId).orElse(null);
    }

    @Override
    public Property getResidentialDetailsById(Long propertyId) {
        return propertyRepository.findById(propertyId).orElse(null);
    }

    @Override
    public List<Property> fetchLandPlotList(LandPlotRequestDto landPlotRequestDto) {
        List<String> locations = landPlotRequestDto.getLocation();
        if (locations != null && locations.isEmpty()) {
            landPlotRequestDto.setLocation(null);
        } else if (locations != null) {
            landPlotRequestDto.setLocation(
                    locations.stream()
                            .filter(loc -> loc != null)
                            .map(String::toLowerCase)
                            .collect(Collectors.toList())
            );
        }

        String checkPhoto = "0";
        String boundaryWall = "0";
        if (landPlotRequestDto.getShownOnly() != null && landPlotRequestDto.getShownOnly().contains("With Photos")) {
            checkPhoto = "1";
        }
        if (landPlotRequestDto.getShownOnly() != null && landPlotRequestDto.getShownOnly().contains("Having Boundary Wall")) {
            boundaryWall = "1";
        }

        return propertyRepository.fetchLandPlotList(
                landPlotRequestDto.getLocation(),
                landPlotRequestDto.getMinRent(),
                landPlotRequestDto.getMaxRent(),
                landPlotRequestDto.getMinArea(),
                landPlotRequestDto.getMaxArea(),
                checkPhoto,
                boundaryWall
        );
    }

    @Override
    public List<Property> fetchPgList() {
        return propertyRepository.findByPropertyCategoryAndPropertyAd("Residential", "PG/Hostel");
    }

    @Override
    public String fetchSearchScreen(SearchRequestDto searchRequestDto, Model model) {
        String screen = "error";
        if(searchRequestDto.getSearchType().equalsIgnoreCase("commercial")){
            if(searchRequestDto.getSubSearch().equalsIgnoreCase("Buy")){
                screen ="property/commercial/buy";
            } else if (searchRequestDto.getSubSearch().equalsIgnoreCase("Rent")) {
                screen ="property/commercial/rent";
            }
        }
        else if(searchRequestDto.getSearchType().equalsIgnoreCase("buy")){
            if(searchRequestDto.getSubSearch().equalsIgnoreCase("full")){
                screen ="property/sale";
            }
        }
        else if (searchRequestDto.getSearchType().equalsIgnoreCase("rent")){
            if(searchRequestDto.getSubSearch().equalsIgnoreCase("full")){
                screen ="property/rent";
            }
        }
        return screen;
    }
}

package com.nobroker.nobroker.service;

import com.nobroker.nobroker.dto.CommercialRequestDto;
import com.nobroker.nobroker.dto.ResidentialRequestDto;
import com.nobroker.nobroker.entity.Property;
import com.nobroker.nobroker.repository.PropertyRepository;
import org.springframework.stereotype.Service;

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
    public List<Property> fetchCommercialRentList(CommercialRequestDto commercialRequestDto, String propertyAd) {
        if (commercialRequestDto.getFurnishing() != null && commercialRequestDto.getFurnishing().isEmpty()) {
            commercialRequestDto.setFurnishing(null);
        }
        if (commercialRequestDto.getParking() != null && commercialRequestDto.getParking().isEmpty()) {
            commercialRequestDto.setParking(null);
        }
        if (commercialRequestDto.getLocation() != null && commercialRequestDto.getLocation().isEmpty()) {
            commercialRequestDto.setLocation(null);
        }
        return propertyRepository.fetchCommercialRentList(
                commercialRequestDto.getCity(),
                commercialRequestDto.getMinRent(),
                commercialRequestDto.getMaxRent(),
                commercialRequestDto.getMinArea(),
                commercialRequestDto.getMaxArea(),
                commercialRequestDto.getFurnishing(),
                commercialRequestDto.getParking(),
                commercialRequestDto.getLocation()
        );
    }

    @Override
    public List<Property> fetchRentList(ResidentialRequestDto residentialRequestDto) {
        if (residentialRequestDto.getLocation() != null && residentialRequestDto.getLocation().isEmpty()) {
            residentialRequestDto.setLocation(null);
        }else {
            residentialRequestDto.getLocation().stream().map(String::toLowerCase).collect(Collectors.toList());
        }
        if (residentialRequestDto.getFurnishing() != null && residentialRequestDto.getFurnishing().isEmpty()) {
            residentialRequestDto.setFurnishing(null);
        }
        return propertyRepository.fetchRentList(
                residentialRequestDto.getCity(),
                residentialRequestDto.getLocation(),
                residentialRequestDto.getBhkTypes(),
                residentialRequestDto.getMinRent(),
                residentialRequestDto.getMaxRent(),
                residentialRequestDto.getLeaseType(),
                residentialRequestDto.getBuildingType(),
                residentialRequestDto.getFurnishing(),
                residentialRequestDto.getParking()
        );
    }

    @Override
    public List<Property> fetchCommercialList(String propertyCategory, String propertyAd) {
        return propertyRepository.findByPropertyCategoryAndPropertyAd(propertyCategory, propertyAd);
    }
}

package com.nobroker.nobroker.service;

import com.nobroker.nobroker.dto.ResidentialRequestDto;
import com.nobroker.nobroker.entity.Property;
import com.nobroker.nobroker.repository.PropertyRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import java.util.List;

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
    public List<Property> fetchRentList(ResidentialRequestDto residentialRequestDto) {
        if (residentialRequestDto.getLocation() != null && residentialRequestDto.getLocation().isEmpty()) {
            residentialRequestDto.setLocation(null);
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

}

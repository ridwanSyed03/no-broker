package com.nobroker.nobroker.service;

import com.nobroker.nobroker.entity.Property;
import com.nobroker.nobroker.repository.PropertyRepository;
import org.springframework.stereotype.Service;

@Service
public class PropertyServiceImpl implements PropertyService{
    private final PropertyRepository propertyRepository;

    public PropertyServiceImpl(PropertyRepository propertyRepository) {
        this.propertyRepository = propertyRepository;
    }

    @Override
    public void saveProperty(Property property) {
        propertyRepository.save(property);
    }
}

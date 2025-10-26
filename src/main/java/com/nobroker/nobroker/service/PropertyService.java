package com.nobroker.nobroker.service;

import com.nobroker.nobroker.dto.CommercialRequestDto;
import com.nobroker.nobroker.dto.ResidentialRequestDto;
import com.nobroker.nobroker.entity.Property;
import org.hibernate.query.Page;

import java.util.List;

public interface PropertyService {
    Property saveProperty(Property property);

    List<Property> fetchCommercialRentList(CommercialRequestDto propertyCategory, String propertyAd);

    List<Property> fetchCommercialList(String propertyCategory, String propertyAd);

    List<Property> fetchRentList(ResidentialRequestDto residentialRequestDto);
}

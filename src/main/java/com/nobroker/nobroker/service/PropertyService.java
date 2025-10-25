package com.nobroker.nobroker.service;

import com.nobroker.nobroker.entity.Property;

import java.util.List;

public interface PropertyService {
    Property saveProperty(Property property);

    List<Property> fetchRentList();

    List<Property> fetchCommercialList(String propertyCategory, String propertyAd);
}

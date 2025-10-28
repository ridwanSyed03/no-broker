package com.nobroker.nobroker.service;

import com.nobroker.nobroker.dto.*;
import com.nobroker.nobroker.entity.Property;
import org.springframework.ui.Model;

import java.util.List;

public interface PropertyService {
    Property saveProperty(Property property);

    List<Property> fetchCommercialList(CommercialRequestDto propertyCategory, String propertyAd);

//    List<Property> fetchCommercialList(String propertyCategory, String propertyAd);

    List<Property> fetchResidentialList(ResidentialRequestDto residentialRequestDto, String rent);

    List<Property> fetchSaleList();

    Property getCommercialDetailsById(Long propertyId);

    Property getResidentialDetailsById(Long propertyId);

    List<Property> fetchLandPlotList(LandPlotRequestDto landPlotRequestDto);

    List<Property> fetchPgList(PgRequestDto pgRequestDto);

    String fetchSearchScreen(SearchRequestDto searchRequestDto, Model model);

    List<Property> fetchFlatmateList(FlatmateRequestDto flatmateRequestDto);

    List<Property> getProperties();

    Property getPropertyById(Long propertyId);

    void deleteProperty(Long propertyId);
}

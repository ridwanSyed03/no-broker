package com.nobroker.nobroker.service;

import com.nobroker.nobroker.dto.CommercialRequestDto;
import com.nobroker.nobroker.dto.LandPlotRequestDto;
import com.nobroker.nobroker.dto.ResidentialRequestDto;
import com.nobroker.nobroker.dto.SearchRequestDto;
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

    List<Property> fetchPgList();

    String fetchSearchScreen(SearchRequestDto searchRequestDto, Model model);
}

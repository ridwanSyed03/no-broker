package com.nobroker.nobroker.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FlatmateRequestDto {
    private String city;
    private List<String> location;
    private List<String> roomType;
    private List<String> tenantType;
    private Integer minRent;
    private Integer maxRent;
    private List<String> furnishing;
    private List<String> shownOnly;
    private List<String> buildingType;
    private List<String> propertyTypes;
}

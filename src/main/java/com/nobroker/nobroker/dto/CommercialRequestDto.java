package com.nobroker.nobroker.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CommercialRequestDto {
    private List<String> propertyTypes = new ArrayList<>();
    private Integer minRent;
    private Integer maxRent;
    private Integer minArea;
    private Integer maxArea;
    private List<String> furnishing = new ArrayList<>();
    private List<String> parking = new ArrayList<>();
    private List<String> location;
    private String city = "Bangalore";
}
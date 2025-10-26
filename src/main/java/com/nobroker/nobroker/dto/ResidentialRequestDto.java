package com.nobroker.nobroker.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ResidentialRequestDto {

    private List<String> bhkTypes;
    private Integer minRent;
    private Integer maxRent;
    private List<String> leaseType;
    private List<String> buildingType;
    private List<String> furnishing;
    private Boolean parking;

    private String sortBy;
    private String sortDirection;

    private List<String> location;
    private String city = "Bangalore"; //"Bengaluru";

    private Integer pageNumber;
    private Integer pageSize;
}
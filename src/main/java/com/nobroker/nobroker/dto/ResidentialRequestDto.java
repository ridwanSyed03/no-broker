package com.nobroker.nobroker.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ResidentialRequestDto {

    private List<String> bhkTypes;

    private Integer minRent;
    private Integer maxRent;

    private Boolean visitProperty;

    private String availability;

    private Boolean family;
    private Boolean company;
    private Boolean bachelorMale;
    private Boolean bachelorFemale;

    private Boolean apartment;
    private Boolean independentHouse;
    private Boolean gatedCommunityVilla;

    private Boolean fullFurnishing;
    private Boolean semiFurnishing;
    private Boolean noFurnishing;

    private Boolean twoWheelerParking;
    private Boolean fourWheelerParking;

    private Boolean leaseProperty;

    private String sortBy; // e.g., "createdAt", "expectedRent", etc.
    private String sortDirection; // e.g., "asc" or "desc"

    private String location;
    private String city;

    private Integer pageNumber;
    private Integer pageSize;
}
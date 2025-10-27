package com.nobroker.nobroker.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SearchRequestDto {
    private String city;
    private List<String> location;
    private String searchType;
    private String subSearch;
    private String bhkType;
    private String tenantType;
    private String roomType;
    private String propertyStatus;
    private String propertyType;
    private String searchQuery;
}

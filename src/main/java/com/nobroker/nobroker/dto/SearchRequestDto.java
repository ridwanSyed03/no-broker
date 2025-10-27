package com.nobroker.nobroker.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SearchRequestDto {
    private String city = "Bengaluru";
    private String searchType;
    private String subSearch;
    private String bhkType;
    private String tenantType;
    private String roomType;
    private String propertyStatus;
    private String propertyType;
    private String searchQuery;
}

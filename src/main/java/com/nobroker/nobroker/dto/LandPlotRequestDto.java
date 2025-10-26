package com.nobroker.nobroker.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LandPlotRequestDto {
    private Integer minRent;
    private Integer maxRent;
    private Integer minArea;
    private Integer maxArea;

    private List<String> shownOnly = new ArrayList<>();
    private List<String> amenities = new ArrayList<>();

    private List<String> location;
    private String city = "Bangalore";
}

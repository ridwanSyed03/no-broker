package com.nobroker.nobroker.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PgRequestDto {
    private String pgFor;
    private List<String> roomType = new ArrayList<>();
    private List<String> preferredFor = new ArrayList<>();
    private List<String> shownOnly = new ArrayList<>();

    private Integer minRent;
    private Integer maxRent;

    private String location;
    private String city;
}

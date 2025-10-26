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
    private List<String> roomType;
    private List<String> preferredFor;
    private List<String> shownOnly;

    private Integer minRent;
    private Integer maxRent;

    private List<String> location;
    private String city = "Bangalore";
}

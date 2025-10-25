package com.nobroker.nobroker.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "land_amenities")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class LandAmenities {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String waterSupply;
    private String electricityConnection;
    private String sewageConnection;
    private Integer widthOfFacingRoad;
    private Boolean gatedSecurity;
}

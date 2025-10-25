package com.nobroker.nobroker.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "commercial_amenities")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class CommercialAmenities {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String powerBackup;
    private String lift;
    private String parking;
    private String washroom;
    private Boolean waterStorageFacility;
    private Boolean security;
    private Boolean wifi;
    private String currentPropertyCondition;
    private String currentlyRunningBusiness;
}

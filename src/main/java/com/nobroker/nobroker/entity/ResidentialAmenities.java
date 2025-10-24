package com.nobroker.nobroker.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "residential_amenities")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class ResidentialAmenities {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int bathrooms;
    private int balcony;
    private String waterSupply;
    private Boolean isPetAllowed;
    private Boolean isGymAvailable;
    private Boolean isNonVegAllowed;
    private Boolean isGatedSecurity;
    private String propertyShownBy;
    private String propertyCondition;
    private Boolean isLift;
    private Boolean isInterCom;
    private Boolean isChildrenPlayArea;
    private Boolean isServentRoom;
    private Boolean isRainWaterHarvesting;
    private Boolean isHouseKeeping;
    private Boolean isVisitorParking;
    private Boolean isInternetService;
    private Boolean isClubHouse;
    private Boolean isSwimmingPool;
    private Boolean isFireSafety;
    private Boolean isShoppingCentre;
    private Boolean isPark;
    private Boolean isSewageTreatmentPlant;
    private Boolean isPowerBackup;
    private Boolean isGasPipeLine;
}

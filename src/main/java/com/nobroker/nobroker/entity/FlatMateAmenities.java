package com.nobroker.nobroker.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "flatmate_amenities")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class FlatMateAmenities {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Boolean isAttachedBathroom;
    private Boolean isAcRoom;
    private Boolean isBalcony;
    private Boolean isNonVeg;
    private Boolean isSmoking;
    private Boolean isDrinking;
    private Boolean isGym;
    private Boolean isGatedSecurity;
    private String waterSupply;
    private String propertyShownBy;
    private Boolean isLift;
    private Boolean isSwimmingPool;
    private Boolean isClubHouse;
    private Boolean isPowerBackUp;
    private Boolean isPark;
    private Boolean isHouseKeeping;
    private Boolean isGasPipeLine;
    private Boolean isVisitorParking;
    private Boolean isShoppingCentre;
    private Boolean isInterCom;
    private Boolean isSewageTreatmentPlant;
    private Boolean isFireSafety;
}

package com.nobroker.nobroker.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "pg_amenities")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class PGAmenities {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Boolean isLaundry;
    private Boolean isRoomCleaning;
    private Boolean isWardenFacility;
    private Boolean isCommonTv;
    private Boolean isLift;
    private Boolean isWifi;
    private Boolean isPowerBackup;
    private Boolean isMess;
    private Boolean isRefrigerator;
    private Boolean isCookingAllowed;
    private String Parking;
    private Boolean isCupboard;
    private Boolean isTv;
    private Boolean isBedding;
    private Boolean isGeyser;
    private Boolean isAc;
    private Boolean isAttachedBathroom;
    private Boolean isNoSmoking;
    private Boolean isNoGuardianStay;
    private Boolean isNoDrinking;
    private Boolean isNoNonVeg;
    private String preferredGuests;
}

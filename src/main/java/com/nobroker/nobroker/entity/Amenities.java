package com.nobroker.nobroker.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "amenities")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Amenities {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "property_id", nullable = false)
    private Property property;

    // ===== UNIVERSAL AMENITIES (All Property Types) =====
    private boolean waterSupply;
    private boolean waterStorage;
    private String waterSupplyType; // Corporation, Borewell, Both, Tanker
    private Boolean powerBackup;
    private Boolean security;
    private boolean cctv;
    private boolean fireSafety;
    private Boolean parking;
    private String parkingType; // Two Wheeler, Four Wheeler, Both
    private Integer parkingCount;
    private Boolean lift;
    private boolean internet;
    private Boolean wifi;
    private boolean intercom;

    // ===== RESIDENTIAL AMENITIES (Buy/Rent Houses, Flats) =====
    private boolean airConditioner;
    private boolean geyser;
    private boolean modularKitchen;
    private boolean refrigerator;
    private boolean washingMachine;
    private boolean microwave;
    private boolean tv;
    private boolean sofa;
    private boolean diningTable;
    private boolean beds;
    private boolean wardrobes;
    private boolean curtains;

    // Bathroom Specific
    private Boolean attachedBathroom;
    private boolean showerCubicle;
    private boolean bathtub;

    // Outdoor & Balcony
    private boolean balcony;
    private boolean terrace;
    private boolean garden;
    private boolean swimmingPool;
    private boolean gym;

    // ===== PG/HOSTEL SPECIFIC AMENITIES =====
    private boolean foodProvided;
    private String foodType; // Veg, Non-Veg, Both
    private Integer mealsPerDay;
    private boolean commonArea;
    private boolean commonTv;
    private boolean commonRefrigerator;
    private boolean commonKitchen;
    private boolean commonWashingMachine;
    private boolean locker;
    private boolean studyTable;
    private boolean chair;
    private boolean mattress;
    private boolean cupboard;

    // PG Room Types & Restrictions
    private boolean smokingAllowed;
    private boolean alcoholAllowed;
    private boolean oppositeGenderAllowed;
    private boolean petsAllowed;
    private boolean overnightGuestsAllowed;
    private boolean visitorsAllowed;
    private String visitorTimings;

    // ===== FLATMATES SPECIFIC AMENITIES =====
    private boolean cookingAllowed;
    private boolean utensilsProvided;
    private boolean housekeeping;
    private String housekeepingFrequency; // Daily, Weekly, Monthly
    private String preferredTenantType; // Boys, Girls, Family, Company
    private boolean mess;
    private boolean nonVegAllowed;

    // ===== COMMERCIAL PROPERTY AMENITIES =====
    private boolean receptionArea;
    private boolean conferenceRoom;
    private boolean pantry;
    private boolean cabin;
    private boolean workStation;
    private boolean serverRoom;
    private boolean acCentralized;
    private boolean falseCeiling;
    private boolean flooring;
    private String flooringType; // Marble, Tiles, Wooden, Carpet

    // Commercial Specific
    private boolean warehouseStorage;
    private boolean loadingDock;
    private boolean heavyPowerSupply;
    private boolean threePhaseElectricity;
    private boolean freightElevator;
    private boolean showroomDisplay;
    private boolean retailSpace;
    private boolean officeSpace;
    private boolean industrialSpace;

    // ===== PLOT/LAND SPECIFIC AMENITIES =====
    private boolean boundaryWall;
    private boolean gate;
    private boolean approachRoad;
    private String roadType; // Tarred, Concrete, Mud, Gravel
    private boolean streetLight;
    private boolean drainage;
    private String electricityConnection;
    private boolean waterConnection;

    // Plot/Land Features
    private boolean cornerPlot;
    private boolean mainRoadFacing;
    private boolean registrationDone;
    private boolean naApproved;
    private boolean clearTitle;

    // ===== SOCIETY/COMMUNITY AMENITIES =====
    private boolean clubHouse;
    private boolean childernPlayArea;
    private boolean park;
    private boolean joggingTrack;
    private boolean communityHall;
    private boolean indoorGames;
    private boolean gasPipeline;
    private boolean rainWaterHarvesting;
    private boolean solarWaterHeating;
    private boolean shoppingCenter;
    private boolean sweageTreatmentPlant;

    // ===== SERVICES & MAINTENANCE =====
    private boolean housekeepingService;
    private boolean securityService;
    private boolean maintenanceStaff;
    private boolean wasteDisposal;
    private boolean pestControl;

    // ===== ADDITIONAL FEATURES =====
    private boolean furnished;
    private String furnishingType; // Fully Furnished, Semi-Furnished, Unfurnished
    private boolean vaastuCompliant;
    private boolean wheelchairAccessible;
    private boolean petFriendly;
    private boolean smokeFree;

    private String sewageConnection;
    private int roadWidth;

    // ===== TIMESTAMPS =====
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}

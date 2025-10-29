package com.nobroker.nobroker.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "properties")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Property {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Basic Information
    //@Column(nullable = false)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    // Property Category & Type
    private String propertyCategory; // Residential, Commercial, Plot/Land

    //@Column(nullable = false)
    private String propertyAd; // Buy, Rent, PG, Flatmates, Commercial, Plot

    private String apartmentType; // Apartment, Independent House, Gated Community Villa, Independent Villa, Farm House, Other

    private String availabilityStatus;

    // Price Information
    private Double price;
    private Double expectedRent;
    private Double securityDeposit; // For Rent properties
    private boolean priceNegotiable; // Yes/No
    private Double maintenanceCost;

    // Residential Property Details
    private String bhkType; // 1 RK, 1 BHK, 2 BHK, 3 BHK, 4 BHK, 4+ BHK
    private Integer bathroom;
    private Integer balconies;

    // Area Details
    private Double builtUpArea;
    private Double carpetArea;

    // Floor Information
    private Integer floorNumber;
    private Integer totalFloors;
    private String floorType; // wooden, marble etc..

    // Property Age & Condition
    private String propertyAge; // Under Construction, New, 0-1 Year, 1-5 Years, 5-10 Years, 10+ Years
    private String facing; // North, South, East, West, North-East, North-West, South-East, South-West
    private LocalDate availableFrom;
    private String parkingType;

    // Furnishing Status
    private String furnishing; // Furnished, Semi-Furnished, Unfurnished

    // PG Specific Fields
    private String pgFor; // Boys, Girls, Both, Family
    private String pgRoomType; // Single, Double, Triple, Four Sharing, Dormitory
    private boolean foodIncluded; // Yes/No
    private String pgType; // Paying Guest, Hostel, Service Apartment

    // Flatmates Specific Fields
    private String preferredTenant; // Boys, Girls, Family, Company, Anyone
    private String flatRoomType; //single room/shared room

    // Commercial Property Specific
    private String commercialType; // Office, Shop, Showroom, Warehouse, Industrial, Business Center
    private String commercialUnitType; // Entire Building, Floor, Unit, Shop

    // Plot/Land Specific
    private String plotType; // Residential Plot, Commercial Plot, Agricultural Land, Industrial Land
    private Double plotArea;
    private Double plotLength;
    private Double plotWidth;
    private String ownershipType; // Freehold, Leasehold, Power of Attorney
    private String gatedProject; // Yes/No
    private String boundaryWall; // Yes/No

    // Status & Approval
    private String status = "AVAILABLE"; // AVAILABLE, SOLD, RENTED, UNDER_AGREEMENT
    private String approvalStatus = "PENDING"; // PENDING, APPROVED, REJECTED
    private String availabilityType;

    private LocalTime startTime;
    private LocalTime endTime;

    private boolean depositNegotiable;

    @OneToMany(mappedBy = "property", cascade = {CascadeType.PERSIST,CascadeType.REMOVE, CascadeType.MERGE}, orphanRemoval = true)
    private List<Photo> photos = new ArrayList<>();

    @OneToOne(cascade = {CascadeType.PERSIST, CascadeType.REMOVE, CascadeType.MERGE})
    @JoinColumn(name = "location_id")
    private Location location;

    @OneToOne(cascade = {CascadeType.PERSIST, CascadeType.REMOVE, CascadeType.MERGE})
    @JoinColumn(name = "residential_amenities_id" )
    private ResidentialAmenities residentialAmenities;

    @OneToOne(cascade = {CascadeType.PERSIST, CascadeType.REMOVE, CascadeType.MERGE})
    @JoinColumn(name = "land_amenities_id" )
    private LandAmenities landAmenities;

    @OneToOne(cascade = {CascadeType.PERSIST, CascadeType.REMOVE, CascadeType.MERGE})
    @JoinColumn(name = "pg_amenities_id" )
    private PGAmenities pgAmenities;

    @JoinColumn(name = "commercial_amenities_id")
    @OneToOne(cascade = {CascadeType.PERSIST, CascadeType.REMOVE, CascadeType.MERGE})
    private CommercialAmenities commercialAmenities;

    @JoinColumn(name = "flatmate_amenities_id" )
    @OneToOne(cascade = {CascadeType.PERSIST, CascadeType.REMOVE, CascadeType.MERGE})
    private FlatMateAmenities flatMateAmenities;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToMany(mappedBy = "favouriteProperties")
    private List<User> favouritedBy = new ArrayList<>();

    @Transient
    private boolean isFavourite;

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
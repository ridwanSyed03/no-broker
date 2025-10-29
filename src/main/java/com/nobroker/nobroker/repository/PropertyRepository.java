package com.nobroker.nobroker.repository;

import com.nobroker.nobroker.entity.Property;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface PropertyRepository extends JpaRepository<Property, Long> {

    @Query("""
    SELECT p
    FROM Property p
    JOIN p.location l
    WHERE p.propertyAd = :type
      AND p.propertyCategory = 'Residential'
      AND (:minRent IS NULL OR p.expectedRent >= :minRent)
      AND (:maxRent IS NULL OR p.expectedRent <= :maxRent)
      AND (:bhkTypes IS NULL OR p.bhkType IN :bhkTypes)
      AND (:buildingTypes IS NULL OR p.apartmentType IN :buildingTypes)
      AND (:furnishings IS NULL OR p.furnishing IN :furnishings)
      AND (:city IS NULL OR LOWER(l.city) = LOWER(:city))
      AND (:parking IS NULL OR (:parking = FALSE OR (p.parkingType IS NOT NULL AND p.parkingType != '')))
      AND (:leaseTypes IS NULL OR p.preferredTenant IN :leaseTypes)
      AND (:locations IS NULL OR LOWER(l.locality) IN :locations)
    """)
    List<Property> fetchResidentialList(
            @Param("city") String city,
            @Param("locations") List<String> locations,
            @Param("bhkTypes") List<String> bhkTypes,
            @Param("minRent") Integer minRent,
            @Param("maxRent") Integer maxRent,
            @Param("leaseTypes") List<String> leaseTypes,
            @Param("buildingTypes") List<String> buildingTypes,
            @Param("furnishings") List<String> furnishings,
            @Param("parking") Boolean parking,
            @Param("type") String type
    );

    @Query("""
    SELECT p
    FROM Property p
    JOIN p.location l
    JOIN p.commercialAmenities a
    WHERE p.propertyAd = :property
      AND p.propertyCategory = 'Commercial'
      AND (:city IS NULL OR LOWER(l.city) = LOWER(:city))
      AND (:minRent IS NULL OR p.expectedRent >= :minRent)
      AND (:maxRent IS NULL OR p.expectedRent <= :maxRent)
      AND (:minArea IS NULL OR p.builtUpArea >= :minArea)
      AND (:maxArea IS NULL OR p.builtUpArea <= :maxArea)
      AND (:furnishings IS NULL OR p.furnishing IN :furnishings)
      AND (:parking IS NULL OR a.parking IN :parking)
      AND (:locations IS NULL OR LOWER(l.locality) IN :locations)
    """)
    List<Property> fetchCommercialRentList(
            @Param("city") String city,
            @Param("minRent") Integer minRent,
            @Param("maxRent") Integer maxRent,
            @Param("minArea") Integer minArea,
            @Param("maxArea") Integer maxArea,
            @Param("furnishings") List<String> furnishings,
            @Param("parking") List<String> parking,
            @Param("locations") List<String> locations,
            @Param("property") String propertyAd);

    @Query("""
    SELECT p
    FROM Property p
    JOIN p.location l
    WHERE p.propertyCategory = 'Land/Plot'
      AND (:locations IS NULL OR LOWER(l.locality) IN :locations)
      AND (:minRent IS NULL OR p.price >= :minRent)
      AND (:maxRent IS NULL OR p.price <= :maxRent)
      AND (:minArea IS NULL OR p.plotArea >= :minArea)
      AND (:maxArea IS NULL OR p.plotArea <= :maxArea)
      AND (:checkPhoto = '0' OR p.photos IS NOT EMPTY)
      AND (:boundary = '0' OR p.boundaryWall = 'Yes')
    """)
    List<Property> fetchLandPlotList(
            @Param("locations") List<String> locations,
            @Param("minRent") Integer minRent,
            @Param("maxRent") Integer maxRent,
            @Param("minArea") Integer minArea,
            @Param("maxArea") Integer maxArea,
            @Param("checkPhoto") String checkPhoto,
            @Param("boundary") String shownOnly);

    List<Property> findByPropertyCategoryAndPropertyAd(String residential, String s);

    @Query("""
    SELECT p
    FROM Property p
    JOIN p.location l
    WHERE LOWER(p.propertyAd) = 'flatmates'
    AND (:locations IS NULL OR LOWER(l.locality) IN :locations)
    AND (:roomType IS NULL OR p.flatRoomType IN :roomType)
    AND (:minRent IS NULL OR p.expectedRent >= :minRent)
    AND (:maxRent IS NULL OR p.expectedRent <= :maxRent)
    AND (:furnishings IS NULL OR p.furnishing IN :furnishings)
    """)
    List<Property> fetchFlatmateList(
            @Param("roomType") List<String> roomType,
            @Param("minRent") Integer minRent,
            @Param("maxRent") Integer maxRent,
            @Param("furnishings") List<String> furnishings,
            @Param("locations") List<String> locations
            );

    @Query("""
    SELECT p
    FROM Property p
    JOIN p.location l
    LEFT JOIN p.pgAmenities a
    WHERE LOWER(p.propertyAd) = 'pg/hostel'
      AND (:pgFor = 'Anyone' OR :pgFor IS NULL OR p.pgFor = :pgFor)
      AND (:locations IS NULL OR LOWER(l.locality) IN :locations)
      AND (:minRent IS NULL OR p.expectedRent >= :minRent)
      AND (:maxRent IS NULL OR p.expectedRent <= :maxRent)
      AND (:roomType IS NULL OR p.pgRoomType IN :roomType)
      AND (:preferredFor IS NULL OR a.preferredGuests IN :preferredFor)
      AND (:checkPhoto = '0' OR p.photos IS NOT EMPTY)
    """)
    List<Property> fetchPgList(@Param("pgFor") String pgFor,
                               @Param("roomType") List<String> roomType,
                               @Param("locations") List<String> locations,
                               @Param("preferredFor") List<String> preferredFor,
                               @Param("minRent") Integer minRent,
                               @Param("maxRent") Integer maxRent,
                               @Param("checkPhoto") String checkPhoto);

    @Query("SELECT p FROM User u JOIN u.properties p WHERE u.phone = :phoneNo")
    List<Property> findPropertiesByUserPhone(@Param("phoneNo") String phoneNo);
}
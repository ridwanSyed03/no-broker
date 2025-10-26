package com.nobroker.nobroker.repository;

import com.nobroker.nobroker.entity.Property;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface PropertyRepository extends JpaRepository<Property, Long> {

//    AND (:locations IS NULL OR l.locality IN :locations)
    @Query("SELECT p FROM Property p join p.location l where p.propertyAd = :type " +
            "AND p.propertyCategory = 'Residential' " +
            "AND p.expectedRent >= :minRent AND p.expectedRent <= :maxRent " +
            "AND (:bhkTypes IS NULL OR p.bhkType IN :bhkTypes) " +
            "AND (:buildingTypes IS NULL OR p.apartmentType IN :buildingTypes) " +
            "And (:furnishings IS NULL OR p.furnishing IN :furnishings) " +
            "AND (:city IS NULL OR LOWER(l.city) = LOWER(:city)) " +
            "AND (:parking IS NULL OR (:parking = FALSE OR (p.parkingType IS NOT NULL AND p.parkingType != ''))) " +
            "AND (:leaseTypes IS NULL or p.preferredTenant IN :leaseTypes) " +
            "AND (:locations IS NULL OR LOWER(l.locality) IN :locations)")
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

    List<Property> findByPropertyCategoryAndPropertyAd(String propertyCategory, String propertyAd);

    @Query("SELECT p FROM Property p join p.location l join p.commercialAmenities a where p.propertyAd = :property " +
            "AND p.propertyCategory = 'Commercial' " +
            "AND (:city IS NULL OR LOWER(l.city) = LOWER(:city)) " +
            "AND p.expectedRent >= :minRent AND p.expectedRent <= :maxRent " +
            "AND p.builtUpArea >= :minArea AND p.builtUpArea <= :maxArea " +
            "AND (:furnishings IS NULL OR p.furnishing IN :furnishings) " +
            "AND (:parking IS NULL OR a.parking IN :parking) " +
            "AND (:locations IS NULL OR LOWER(l.locality) IN :locations)")
    List<Property> fetchCommercialRentList(
            @Param("city") String city,
            @Param("minRent") Integer minRent,
            @Param("maxRent") Integer maxRent,
            @Param("minArea") Integer minArea,
            @Param("maxArea") Integer maxArea,
            @Param("furnishings") List<String> furnishing,
            @Param("parking") List<String> parking,
            @Param("locations") List<String> location,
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
            @Param("locations") List<String> location,
            @Param("minRent") Integer minRent,
            @Param("maxRent") Integer maxRent,
            @Param("minArea") Integer minArea,
            @Param("maxArea") Integer maxArea,
            @Param("checkPhoto") String checkPhoto,
            @Param("boundary") String shownOnly);
}

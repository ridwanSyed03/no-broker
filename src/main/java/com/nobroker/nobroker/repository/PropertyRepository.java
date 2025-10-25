package com.nobroker.nobroker.repository;

import com.nobroker.nobroker.entity.Property;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PropertyRepository extends JpaRepository<Property,Long> {
    List<Property> findByPropertyCategoryAndPropertyAd(String propertyCategory, String propertyAd);
}

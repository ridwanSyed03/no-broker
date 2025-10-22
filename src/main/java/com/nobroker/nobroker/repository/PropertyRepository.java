package com.nobroker.nobroker.repository;

import com.nobroker.nobroker.entity.Property;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PropertyRepository extends JpaRepository<Property,Long> {
}

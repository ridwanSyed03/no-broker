package com.nobroker.nobroker.repository;

import com.nobroker.nobroker.entity.Otp;
import com.nobroker.nobroker.entity.Photo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface OtpRepository  extends JpaRepository<Otp,Long> {
    @Query("SELECT o FROM Otp o WHERE o.mobile = :mobile AND o.used = false ORDER BY o.id DESC")
    Optional<Otp> findActiveOtpByMobile(@Param("mobile") String mobile);
}

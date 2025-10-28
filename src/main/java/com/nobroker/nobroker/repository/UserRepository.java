package com.nobroker.nobroker.repository;

import com.nobroker.nobroker.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository  extends JpaRepository<User, Long> {
    Optional<User> findByPhone(String phone);
}

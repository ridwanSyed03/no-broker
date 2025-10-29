package com.nobroker.nobroker.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "users", uniqueConstraints = @UniqueConstraint(columnNames = "phone"))
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class User {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 15)
    private String phone;           // stored without +91

    private String email;           // optional, filled on first-time signup
    private String username;        // optional, filled on first-time signup

    // Spring Security fields
    private String password;        // not used for OTP login, but required by UserDetails
    private boolean enabled = true;

    @OneToMany( mappedBy = "user", cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE})
    private List<Property> properties = new ArrayList<>();

    @ManyToMany
    @JoinTable(
            name = "user_favourites",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "property_id"),
            uniqueConstraints = @UniqueConstraint(columnNames = {"user_id", "property_id"})
    )
    private List<Property> favouriteProperties = new ArrayList<>();

}
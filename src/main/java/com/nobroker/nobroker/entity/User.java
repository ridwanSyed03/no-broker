package com.nobroker.nobroker.entity;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    private String name;
    private String phone;
    private String role; // "OWNER", "TENANT", "ADMIN"
    private Boolean isVerified = false;
    private Long createdDate;

//    @OneToMany(mappedBy = "user")
//    private List<Property> properties = new ArrayList<>();
//
//    @OneToMany(mappedBy = "user")
//    private List<Favorite> favorites = new ArrayList<>();
//
//    @OneToMany(mappedBy = "user")
//    private List<Review> reviews = new ArrayList<>();

    @PrePersist
    protected void onCreate() {
        createdDate = System.currentTimeMillis();
    }
}

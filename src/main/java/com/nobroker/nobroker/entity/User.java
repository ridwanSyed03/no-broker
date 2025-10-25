package com.nobroker.nobroker.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "users")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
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
////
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

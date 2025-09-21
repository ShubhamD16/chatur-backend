package com.majestic.chatur.models;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class UserDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long uid;
    private String name;
    private String phoneNo;
    private String email;
}

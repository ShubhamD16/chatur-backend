package com.majestic.chatur.models;

import java.util.List;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Subject {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long subjectId;
    private String name;
    private String description;
    @OneToMany()
    @JoinColumn(name = "subject_id") // FK in Topic table
    private List<Topic> topics;
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "sale_info_id", referencedColumnName = "id")
    private ProductSaleInfo saleInfo;
}

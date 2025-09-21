package com.majestic.chatur.models;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class ProductSaleInfo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Double price;
    private Double discount;
}

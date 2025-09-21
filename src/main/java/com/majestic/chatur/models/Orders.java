package com.majestic.chatur.models;

import java.util.List;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Orders {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long orderId;
    private long paymentId;
    private long userId;
    @ManyToMany()
    @JoinTable(
        name = "order_product_sale_info",           // join table name
        joinColumns = @JoinColumn(name = "order_id"),        // column in join table for Order
        inverseJoinColumns = @JoinColumn(name = "product_sale_info_id") // column in join table for ProductSaleInfo
    )
    private List<ProductSaleInfo> items;
    private Double amount;
    private String coupon;
    private double discount;
}

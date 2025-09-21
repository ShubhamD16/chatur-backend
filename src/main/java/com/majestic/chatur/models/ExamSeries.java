package com.majestic.chatur.models;

import java.util.List;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class ExamSeries {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long seriesId;
    private String name;
    private String description;
    @OneToMany
    @JoinColumn(name = "series_id",referencedColumnName = "seriesId")
    private List<Exam> allExams;
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "sale_info_id", referencedColumnName = "id")
    private ProductSaleInfo saleInfo;

}

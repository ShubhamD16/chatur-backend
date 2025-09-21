package com.majestic.chatur.models;


import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class ExamSection {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long sectionId;
    @Column(name = "exam_id")
    private Long examId;
    private String name;
    private String description;
    private String subsectionId;
    private String allQuestions;
}

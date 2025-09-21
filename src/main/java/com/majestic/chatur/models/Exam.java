package com.majestic.chatur.models;

import java.util.List;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Exam {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long examId;
    private String name;
    private String description;
    private Integer time;
    private Double totalMarks;
    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "exam_id")
    private List<ExamSection> sections;
    @ManyToMany
    @JoinTable(name = "Exam_Questions", // join table
            joinColumns = @JoinColumn(name = "exam_id"), // current entity column
            inverseJoinColumns = @JoinColumn(name = "question_id") // other entity column
    )
    private List<Question> questions;
}

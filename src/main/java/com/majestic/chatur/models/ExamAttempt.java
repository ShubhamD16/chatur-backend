package com.majestic.chatur.models;

import java.sql.Timestamp;
import java.util.List;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class ExamAttempt {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long userId;
    private Long examId;
    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "attemptId") // foreign key in AttemptedQuestion
    private List<AttemptedQuestion> attemptedQuestions;
    private Double positive;
    private Double negative;
    private Integer totalCorrect;
    private Integer totalIncorrect;
    private Integer rank;
    private Integer attemptedQuestionCount;
    private Timestamp dateAttempted;
}

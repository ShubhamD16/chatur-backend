package com.majestic.chatur.models;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class SubjectPractice {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long practiceId;
    private Long userId;
    private Long subjectId;
    private Long topicId;
    private Long questionId;
    private String answer;
    private String dateTime;
}

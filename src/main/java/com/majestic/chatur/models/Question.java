package com.majestic.chatur.models;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Question{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long qid;
    private String que;
    private String answers;
    private String option1;
    private String option2;
    private String option3;
    private String option4;
    private String explanation;
}

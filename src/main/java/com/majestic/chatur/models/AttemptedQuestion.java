package com.majestic.chatur.models;

import java.sql.Timestamp;

import jakarta.persistence.*;
import lombok.Data;

@Entity()
@Data
public class AttemptedQuestion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long attemptId;
    private String answer;
    private Timestamp attemptedAt;
}

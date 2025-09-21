package com.majestic.chatur.models;

import java.util.List;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Topic {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long topicId;
    private String name;
    private String description;
    @ManyToMany
    @JoinTable(name = "Topic_Questions", // join table
            joinColumns = @JoinColumn(name = "Topic_id"), // current entity column
            inverseJoinColumns = @JoinColumn(name = "question_id") // other entity column
    )
    private List<Question> questions;
}

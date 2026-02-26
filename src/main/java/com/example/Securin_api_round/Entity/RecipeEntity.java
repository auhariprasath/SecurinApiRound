package com.example.Securin_api_round.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Table(name = "recipe")
@Data
public class RecipeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String cuisine;
    private float rating;
    private int prep_time;
    private int cook_time;
    private int total_time;

    @Column(columnDefinition = "TEXT")
    private String description;
    @Embedded
    private Nutrients nutrients;
    private String serves;
}
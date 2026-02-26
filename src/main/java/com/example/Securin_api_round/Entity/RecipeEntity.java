package com.example.Securin_api_round.Entity;

import com.example.Securin_api_round.Converter.NutrientsConverter;
import com.example.Securin_api_round.DTO.NutrientsDTO;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "recipes")
@Data
public class RecipeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String cuisine;
    private Float rating;
    private int prep_time;
    private int cook_time;
    private int total_time;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Convert(converter = NutrientsConverter.class)
    @Column(columnDefinition = "json")
    private NutrientsDTO nutrients;

    private String serves;
}
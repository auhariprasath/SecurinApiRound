package com.example.Securin_api_round.DTO;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class NutrientsDTO {
    private String calories;
    private String carbohydrateContent;
    private String proteinContent;
    private String fatContent;
}

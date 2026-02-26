package com.example.Securin_api_round.Converter;

import com.example.Securin_api_round.DTO.NutrientsDTO;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import org.springframework.stereotype.Component;

@Converter(autoApply = true)
@Component
public class NutrientsConverter implements AttributeConverter<NutrientsDTO, String> {

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public String convertToDatabaseColumn(NutrientsDTO nutrients) {
        if (nutrients == null) {
            return null;
        }
        try {
            return objectMapper.writeValueAsString(nutrients);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Error converting nutrients to JSON string", e);
        }
    }

    @Override
    public NutrientsDTO convertToEntityAttribute(String dbData) {
        if (dbData == null || dbData.trim().isEmpty()) {
            return null;
        }
        try {
            return objectMapper.readValue(dbData, NutrientsDTO.class);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Error converting JSON string to nutrients", e);
        }
    }
}

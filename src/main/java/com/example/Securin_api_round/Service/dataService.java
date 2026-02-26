package com.example.Securin_api_round.Service;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.example.Securin_api_round.Entity.RecipeEntity;
import com.example.Securin_api_round.Repository.RecipeRepo;
import com.example.Securin_api_round.DTO.NutrientsDTO;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

@Component
public class dataService {

    @Autowired
    private RecipeRepo recipeRepo;

    public void extract() {

        ObjectMapper obj = new ObjectMapper();
        List<RecipeEntity> ls = new ArrayList<>();

        try {

            JsonNode node = obj.readTree(
                new File("C:\\Users\\HARIPRASATH\\Desktop\\Securin-api-round\\src\\main\\resources\\recipe.json")
            );

            for (JsonNode root : node) {

                RecipeEntity entity = new RecipeEntity();

                entity.setCuisine(root.path("cuisine").asText(null));
                entity.setTitle(root.path("title").asText(null));
                entity.setRating((float) root.path("rating").asDouble(0));

                int prep = root.path("prep_time").asInt(0);
                int cook = root.path("cook_time").asInt(0);

                entity.setPrep_time(prep);
                entity.setCook_time(cook);
                entity.setTotal_time(prep + cook);

                entity.setDescription(
                    root.path("description").asText(null)
                );

                entity.setServes(
                    root.path("serves").asText(null)
                );

                JsonNode n = root.path("nutrients");

                if (!n.isMissingNode()) {
                    NutrientsDTO nutrients = obj.treeToValue(n, NutrientsDTO.class);
                    entity.setNutrients(nutrients);
                }

                ls.add(entity);
            }

            recipeRepo.saveAll(ls);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
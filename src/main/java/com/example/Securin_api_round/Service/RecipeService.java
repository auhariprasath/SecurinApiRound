package com.example.Securin_api_round.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import com.example.Securin_api_round.Entity.RecipeEntity;
import com.example.Securin_api_round.Repository.RecipeRepo;

@Service
public class RecipeService {

    private final RecipeRepo repo;

    public RecipeService(RecipeRepo repo) {
        this.repo = repo;
    }

    public RecipeEntity addRecipe(RecipeEntity recipe) {

        if (recipe.getTitle() == null || recipe.getTitle().isBlank())
            throw new RuntimeException("Title is required");

        if (recipe.getCuisine() == null || recipe.getCuisine().isBlank())
            throw new RuntimeException("Cuisine is required");

        if (recipe.getPrep_time() < 0 || recipe.getCook_time() < 0)
            throw new RuntimeException("Time must be positive");

        int total = recipe.getPrep_time() + recipe.getCook_time();
        recipe.setTotal_time(total);

        return repo.save(recipe);
    }

    public Map<String, Object> getTopRecipes(int limit) {

        if (limit <= 0) {
            limit = 5;
        }

        Pageable page =
            PageRequest.of(0, limit, Sort.by("rating").descending());

        List<RecipeEntity> recipes =
            repo.findAll(page).getContent();

        Map<String, Object> response = new HashMap<>();
        response.put("data", recipes);

        return response;
    }
}
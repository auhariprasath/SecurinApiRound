package com.example.Securin_api_round.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.data.domain.Pageable;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;  
import org.springframework.stereotype.Service;

import com.example.Securin_api_round.Entity.RecipeEntity;
import com.example.Securin_api_round.Repository.RecipeRepo;

@Service
public class RecipeService {

    private final RecipeRepo repo;

    public RecipeService(RecipeRepo repo) {
        this.repo = repo;
    }

    public RecipeEntity addRecipe(RecipeEntity recipe){

        if(recipe.getTitle() == null || recipe.getCuisine() == null || recipe.getPrep_time() == 0 || recipe.getCook_time() == 0){
            throw new RuntimeException("error");
        }

        int total_time =recipe.getPrep_time() +recipe.getCook_time();
        recipe.setTotal_time(total_time);
        return repo.save(recipe);
    }

    public Map<String, Object> getTopRecipes(int limit) {
        if (limit <= 0) {
            limit = 5;
        }
        Pageable page = PageRequest.of(0,limit,Sort.by("rating").descending());
        List<RecipeEntity> recipes = repo.findAll(page).getContent();
        Map<String, Object> response = new HashMap<>();
        response.put("data", recipes);
        return response;
    }
}
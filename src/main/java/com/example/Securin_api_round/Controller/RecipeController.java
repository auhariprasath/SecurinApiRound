package com.example.Securin_api_round.Controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.Securin_api_round.Entity.RecipeEntity;
import com.example.Securin_api_round.Repository.RecipeRepo;
import com.example.Securin_api_round.Service.RecipeService;
import com.example.Securin_api_round.Service.dataService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
@RequestMapping("/v1")

public class RecipeController {
    @Autowired
    private dataService dataservice;

    @Autowired
    private RecipeService recipeservice;
    
    @PostMapping("/load")
    public void postMethodName() {
        dataservice.extract();;
    }

    @PostMapping("/recipe")
    public RecipeEntity postMethodName(@RequestBody RecipeEntity entity) {
        return recipeservice.addRecipe(entity);
    }

    @GetMapping("/top")
    public Map<String, Object> getTopRecipes(@RequestParam(defaultValue = "5") int limit) {
        return recipeservice.getTopRecipes(limit);
    }
}

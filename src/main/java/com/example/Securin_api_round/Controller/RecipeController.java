package com.example.Securin_api_round.Controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.Securin_api_round.Entity.RecipeEntity;
import com.example.Securin_api_round.Service.RecipeService;
import com.example.Securin_api_round.Service.dataService;

@RestController
@RequestMapping("/recipes")
public class RecipeController {

    @Autowired
    private dataService dataservice;

    @Autowired
    private RecipeService recipeservice;

    @PostMapping("/load")
    public String loadData() {
        dataservice.extract();
        return "JSON Data Loaded Successfully";
    }

    @PostMapping
    public RecipeEntity addRecipe(
        @RequestBody RecipeEntity entity
    ) {
        return recipeservice.addRecipe(entity);
    }

    @GetMapping("/top")
    public Map<String, Object> getTopRecipes(
        @RequestParam(defaultValue = "5") int limit
    ) {
        return recipeservice.getTopRecipes(limit);
    }
}
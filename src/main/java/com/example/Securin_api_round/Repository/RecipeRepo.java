package com.example.Securin_api_round.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Securin_api_round.Entity.RecipeEntity;

@Repository
public interface RecipeRepo extends JpaRepository<RecipeEntity,Long> {
    
}

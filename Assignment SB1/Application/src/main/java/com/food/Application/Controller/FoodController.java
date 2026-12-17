package com.food.Application.Controller;

import com.food.Application.Service.FoodRecommandationService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class FoodController {
    private final FoodRecommandationService foodRecommandationService;

    public FoodController(FoodRecommandationService foodRecommandationService){
        this.foodRecommandationService = foodRecommandationService;
    }

    @GetMapping("/food/default")
    public Map<String,Object> getDefaultFood(){
        return foodRecommandationService.getdefaultFoodDetails();
    }

    @GetMapping("/food/veg")
    public Map<String,Object> getVegetarianFood(){
        return foodRecommandationService.vegetarianFoodDetails();
    }

    @GetMapping("/food/nonveg")
    public Map<String,Object> getNonVegetarianFood(){
        return foodRecommandationService.getNonVegetarianFoodDetails();
    }

    @GetMapping("/food/recommendation")
    public Map<String,Object> getRecommendation(){
        return foodRecommandationService.getRecommendationDetails();
    }



}

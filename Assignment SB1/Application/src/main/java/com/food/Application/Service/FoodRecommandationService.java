package com.food.Application.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import java.util.Map;


@Component
public class FoodRecommandationService {

    private final FoodService defaultFoodService;
    private final FoodService vegetarianFoodService;
    private final FoodService nonvegetarianFoodService;

    //created constructor
    @Autowired
    public FoodRecommandationService(
            FoodService defaultFoodService, @Qualifier("vegFoodService") FoodService vegetarianFoodService,
            @Lazy @Qualifier ("nonVegFoodService") FoodService nonvegetarianFoodService
    ){
        this.defaultFoodService = defaultFoodService;
        this.vegetarianFoodService = vegetarianFoodService;
        this.nonvegetarianFoodService = nonvegetarianFoodService;
    }

    public Map<String,Object> getdefaultFoodDetails(){
        return defaultFoodService.getfooddetails();
    }

    public Map<String,Object> vegetarianFoodDetails(){
        return vegetarianFoodService.getfooddetails();
    }

    public Map<String,Object> getNonVegetarianFoodDetails(){
        return nonvegetarianFoodService.getfooddetails();
    }

    public Map<String,Object> getRecommendationDetails(){
        return defaultFoodService.getfooddetails();
    }
}

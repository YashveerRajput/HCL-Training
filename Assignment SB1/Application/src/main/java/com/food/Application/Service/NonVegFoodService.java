package com.food.Application.Service;

import org.springframework.stereotype.Component;

import java.util.Map;

@Component
class NonVegFoodService implements FoodService{
    public Map<String, Object> getfooddetails(){
        return Map.of("foodType", "Non-Vegetarian",
                "foodName", "Chicken Biryani",
                "price", 280,
                "availability", "Available");
    }
}


package com.food.Application.Service;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import java.util.*;

@Component("vegFoodService")
@Primary
public class VegFoodService implements FoodService {

    @Override
    public Map<String, Object> getfooddetails(){
        return Map.of("fooditem","vegetarian","foodName","Paneer Butter Masala","price",220,"availability","Available");
    }
}

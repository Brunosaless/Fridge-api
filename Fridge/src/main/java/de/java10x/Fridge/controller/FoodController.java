package de.java10x.Fridge.controller;


import de.java10x.Fridge.Service.FoodService;
import de.java10x.Fridge.moodel.Food;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/food")
public class FoodController {


    private final FoodService foodService;

    public FoodController(FoodService foodService) {
        this.foodService = foodService;
    }

    @GetMapping
    public List<Food> getAll(){return foodService.getAll();}

    @PostMapping
    public Food create(@RequestBody Food food){return foodService.save(food);  }

}






package com.example.restaurant.controller;

import com.example.restaurant.model.FoodItem;
import com.example.restaurant.service.FoodItemService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/food-items")
@CrossOrigin
public class FoodItemController {

    private final FoodItemService foodItemService;

    public FoodItemController(FoodItemService foodItemService) {
        this.foodItemService = foodItemService;
    }

    @GetMapping
    public List<FoodItem> getAllFoodItems() {
        return foodItemService.getAllFoodItems();
    }

    @PostMapping
    public FoodItem createFoodItem(@RequestBody Map<String, Object> request) {

        String name = (String) request.get("name");
        String description = (String) request.get("description");
        double price = Double.parseDouble(request.get("price").toString());
        String imageUrl = (String) request.get("imageUrl");
        Long categoryId = Long.parseLong(request.get("categoryId").toString());

        return foodItemService.createFoodItem(name, description, price, imageUrl, categoryId);
    }

    @PutMapping("/{id}")
    public FoodItem updateFoodItem(@PathVariable Long id,
                                   @RequestBody Map<String, Object> request) {

        String name = (String) request.get("name");
        String description = (String) request.get("description");
        double price = Double.parseDouble(request.get("price").toString());
        String imageUrl = (String) request.get("imageUrl");
        Long categoryId = Long.parseLong(request.get("categoryId").toString());

        return foodItemService.updateFoodItem(
                id,
                name,
                description,
                price,
                imageUrl,
                categoryId
        );
    }

    @DeleteMapping("/{id}")
    public void deleteFoodItem(@PathVariable Long id) {
        foodItemService.deleteFoodItem(id);
    }
}
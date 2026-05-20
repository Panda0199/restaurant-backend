package com.example.restaurant.service;

import com.example.restaurant.model.Category;
import com.example.restaurant.model.FoodItem;
import com.example.restaurant.repository.CategoryRepository;
import com.example.restaurant.repository.FoodItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FoodItemService {

    private final FoodItemRepository foodItemRepository;
    private final CategoryRepository categoryRepository;

    public FoodItemService(FoodItemRepository foodItemRepository, CategoryRepository categoryRepository) {
        this.foodItemRepository = foodItemRepository;
        this.categoryRepository = categoryRepository;
    }

    public List<FoodItem> getAllFoodItems() {
        return foodItemRepository.findAll();
    }

    public FoodItem createFoodItem(String name, String description, double price, String imageUrl, Long categoryId) {
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new RuntimeException("Category not found"));

        FoodItem foodItem = new FoodItem(name, description, price, imageUrl, category);
        return foodItemRepository.save(foodItem);
    }

    public FoodItem updateFoodItem(Long id,
                                   String name,
                                   String description,
                                   double price,
                                   String imageUrl,
                                   Long categoryId) {

        FoodItem foodItem = foodItemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Food item not found"));

        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new RuntimeException("Category not found"));

        foodItem.setName(name);
        foodItem.setDescription(description);
        foodItem.setPrice(price);
        foodItem.setImageUrl(imageUrl);
        foodItem.setCategory(category);

        return foodItemRepository.save(foodItem);
    }

    public void deleteFoodItem(Long id) {
        foodItemRepository.deleteById(id);
    }
}
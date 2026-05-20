package com.example.restaurant.service;

import com.example.restaurant.model.Category;
import com.example.restaurant.model.FoodItem;
import com.example.restaurant.repository.CategoryRepository;
import com.example.restaurant.repository.FoodItemRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class FoodItemServiceTest {

    @Mock
    private FoodItemRepository foodItemRepository;

    @Mock
    private CategoryRepository categoryRepository;

    @InjectMocks
    private FoodItemService foodItemService;

    @Test
    void getAllFoodItemsShouldReturnFoodItems() {
        Category category = new Category("01. Special Chicken");

        FoodItem foodItem = new FoodItem(
                "Honey Chicken",
                "Juicy chicken with honey glaze",
                9.99,
                "images/honey-chicken.jpeg",
                category
        );

        when(foodItemRepository.findAll()).thenReturn(List.of(foodItem));

        List<FoodItem> result = foodItemService.getAllFoodItems();

        assertEquals(1, result.size());
        assertEquals("Honey Chicken", result.get(0).getName());

        verify(foodItemRepository).findAll();
    }

    @Test
    void createFoodItemShouldSaveFoodItem() {
        Category category = new Category("01. Special Chicken");

        when(categoryRepository.findById(1L)).thenReturn(Optional.of(category));

        FoodItem savedFoodItem = new FoodItem(
                "Honey Chicken",
                "Juicy chicken with honey glaze",
                9.99,
                "images/honey-chicken.jpeg",
                category
        );

        when(foodItemRepository.save(any(FoodItem.class))).thenReturn(savedFoodItem);

        FoodItem result = foodItemService.createFoodItem(
                "Honey Chicken",
                "Juicy chicken with honey glaze",
                9.99,
                "images/honey-chicken.jpeg",
                1L
        );

        assertEquals("Honey Chicken", result.getName());
        assertEquals(9.99, result.getPrice());
        assertEquals("images/honey-chicken.jpeg", result.getImageUrl());
        assertEquals(category, result.getCategory());

        verify(categoryRepository).findById(1L);
        verify(foodItemRepository).save(any(FoodItem.class));
    }

    @Test
    void createFoodItemShouldThrowExceptionWhenCategoryNotFound() {
        when(categoryRepository.findById(99L)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class, () ->
                foodItemService.createFoodItem(
                        "Honey Chicken",
                        "Juicy chicken with honey glaze",
                        9.99,
                        "images/honey-chicken.jpeg",
                        99L
                )
        );

        assertEquals("Category not found", exception.getMessage());

        verify(categoryRepository).findById(99L);
        verify(foodItemRepository, never()).save(any(FoodItem.class));
    }

    @Test
    void updateFoodItemShouldUpdateExistingFoodItem() {
        Category oldCategory = new Category("Old Category");
        Category newCategory = new Category("02. Noodles");

        FoodItem existingFoodItem = new FoodItem(
                "Old Name",
                "Old Description",
                5.99,
                "images/old.png",
                oldCategory
        );

        when(foodItemRepository.findById(1L)).thenReturn(Optional.of(existingFoodItem));
        when(categoryRepository.findById(2L)).thenReturn(Optional.of(newCategory));
        when(foodItemRepository.save(existingFoodItem)).thenReturn(existingFoodItem);

        FoodItem result = foodItemService.updateFoodItem(
                1L,
                "Chicken Wok Noodle",
                "Stir-fried noodles with chicken",
                8.99,
                "images/chicken-wok-noodle.png",
                2L
        );

        assertEquals("Chicken Wok Noodle", result.getName());
        assertEquals("Stir-fried noodles with chicken", result.getDescription());
        assertEquals(8.99, result.getPrice());
        assertEquals("images/chicken-wok-noodle.png", result.getImageUrl());
        assertEquals(newCategory, result.getCategory());

        verify(foodItemRepository).findById(1L);
        verify(categoryRepository).findById(2L);
        verify(foodItemRepository).save(existingFoodItem);
    }

    @Test
    void updateFoodItemShouldThrowExceptionWhenFoodItemNotFound() {
        when(foodItemRepository.findById(99L)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class, () ->
                foodItemService.updateFoodItem(
                        99L,
                        "New Name",
                        "New Description",
                        10.00,
                        "images/new.png",
                        1L
                )
        );

        assertEquals("Food item not found", exception.getMessage());

        verify(foodItemRepository).findById(99L);
        verify(categoryRepository, never()).findById(anyLong());
        verify(foodItemRepository, never()).save(any(FoodItem.class));
    }

    @Test
    void deleteFoodItemShouldDeleteById() {
        foodItemService.deleteFoodItem(1L);

        verify(foodItemRepository).deleteById(1L);
    }
}
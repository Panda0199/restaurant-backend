package com.example.restaurant.controller;

import com.example.restaurant.dto.CreateOrderRequestDto;
import com.example.restaurant.dto.OrderResponseDto;
import com.example.restaurant.model.Category;
import com.example.restaurant.model.CustomerOrder;
import com.example.restaurant.model.FoodItem;
import com.example.restaurant.repository.CategoryRepository;
import com.example.restaurant.service.FoodItemService;
import com.example.restaurant.service.OrderService;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ControllerTest {

    @Test
    void categoryControllerShouldReturnAllCategories() {
        CategoryRepository categoryRepository = mock(CategoryRepository.class);
        CategoryController categoryController = new CategoryController(categoryRepository);

        Category category = new Category("01. Special Chicken");

        when(categoryRepository.findAll()).thenReturn(List.of(category));

        List<Category> result = categoryController.getAllCategories();

        assertEquals(1, result.size());
        assertEquals("01. Special Chicken", result.get(0).getName());

        verify(categoryRepository).findAll();
    }

    @Test
    void categoryControllerShouldCreateCategory() {
        CategoryRepository categoryRepository = mock(CategoryRepository.class);
        CategoryController categoryController = new CategoryController(categoryRepository);

        Category category = new Category("02. Noodles");

        when(categoryRepository.save(category)).thenReturn(category);

        Category result = categoryController.createCategory(category);

        assertEquals("02. Noodles", result.getName());

        verify(categoryRepository).save(category);
    }

    @Test
    void foodItemControllerShouldReturnAllFoodItems() {
        FoodItemService foodItemService = mock(FoodItemService.class);
        FoodItemController foodItemController = new FoodItemController(foodItemService);

        Category category = new Category("03. Sides");

        FoodItem foodItem = new FoodItem(
                "French Fries",
                "Crispy golden fries",
                3.49,
                "images/fries.png",
                category
        );

        when(foodItemService.getAllFoodItems()).thenReturn(List.of(foodItem));

        List<FoodItem> result = foodItemController.getAllFoodItems();

        assertEquals(1, result.size());
        assertEquals("French Fries", result.get(0).getName());

        verify(foodItemService).getAllFoodItems();
    }

    @Test
    void foodItemControllerShouldCreateFoodItem() {
        FoodItemService foodItemService = mock(FoodItemService.class);
        FoodItemController foodItemController = new FoodItemController(foodItemService);

        Category category = new Category("04. Drinks");

        FoodItem foodItem = new FoodItem(
                "Cocacola",
                "Classic Coca-Cola",
                1.99,
                "images/cocacola.png",
                category
        );

        Map<String, Object> request = new HashMap<>();
        request.put("name", "Cocacola");
        request.put("description", "Classic Coca-Cola");
        request.put("price", 1.99);
        request.put("imageUrl", "images/cocacola.png");
        request.put("categoryId", 4);

        when(foodItemService.createFoodItem(
                "Cocacola",
                "Classic Coca-Cola",
                1.99,
                "images/cocacola.png",
                4L
        )).thenReturn(foodItem);

        FoodItem result = foodItemController.createFoodItem(request);

        assertEquals("Cocacola", result.getName());
        assertEquals(1.99, result.getPrice());

        verify(foodItemService).createFoodItem(
                "Cocacola",
                "Classic Coca-Cola",
                1.99,
                "images/cocacola.png",
                4L
        );
    }

    @Test
    void foodItemControllerShouldUpdateFoodItem() {
        FoodItemService foodItemService = mock(FoodItemService.class);
        FoodItemController foodItemController = new FoodItemController(foodItemService);

        Category category = new Category("02. Noodles");

        FoodItem foodItem = new FoodItem(
                "Chicken Wok Noodle",
                "Stir-fried noodles",
                8.99,
                "images/chicken-wok-noodle.png",
                category
        );

        Map<String, Object> request = new HashMap<>();
        request.put("name", "Chicken Wok Noodle");
        request.put("description", "Stir-fried noodles");
        request.put("price", 8.99);
        request.put("imageUrl", "images/chicken-wok-noodle.png");
        request.put("categoryId", 2);

        when(foodItemService.updateFoodItem(
                1L,
                "Chicken Wok Noodle",
                "Stir-fried noodles",
                8.99,
                "images/chicken-wok-noodle.png",
                2L
        )).thenReturn(foodItem);

        FoodItem result = foodItemController.updateFoodItem(1L, request);

        assertEquals("Chicken Wok Noodle", result.getName());

        verify(foodItemService).updateFoodItem(
                1L,
                "Chicken Wok Noodle",
                "Stir-fried noodles",
                8.99,
                "images/chicken-wok-noodle.png",
                2L
        );
    }

    @Test
    void foodItemControllerShouldDeleteFoodItem() {
        FoodItemService foodItemService = mock(FoodItemService.class);
        FoodItemController foodItemController = new FoodItemController(foodItemService);

        foodItemController.deleteFoodItem(1L);

        verify(foodItemService).deleteFoodItem(1L);
    }

    @Test
    void orderControllerShouldCreateOrder() {
        OrderService orderService = mock(OrderService.class);
        OrderController orderController = new OrderController(orderService);

        CreateOrderRequestDto request = new CreateOrderRequestDto();
        request.setCustomerName("Anik");
        request.setCustomerAddress("Tallinn");

        CustomerOrder order = new CustomerOrder("Anik", "Tallinn");
        order.setTotalPrice(9.99);

        when(orderService.createOrder(request)).thenReturn(order);

        OrderResponseDto result = orderController.createOrder(request);

        assertEquals("Anik", result.getCustomerName());
        assertEquals("Tallinn", result.getCustomerAddress());
        assertEquals(9.99, result.getTotalPrice());

        verify(orderService).createOrder(request);
    }

    @Test
    void orderControllerShouldReturnAllOrders() {
        OrderService orderService = mock(OrderService.class);
        OrderController orderController = new OrderController(orderService);

        CustomerOrder order = new CustomerOrder("Anik", "Tallinn");
        order.setTotalPrice(9.99);

        when(orderService.getAllOrders()).thenReturn(List.of(order));

        List<OrderResponseDto> result = orderController.getAllOrders();

        assertEquals(1, result.size());
        assertEquals("Anik", result.get(0).getCustomerName());

        verify(orderService).getAllOrders();
    }

    @Test
    void orderControllerShouldMarkOrderDelivered() {
        OrderService orderService = mock(OrderService.class);
        OrderController orderController = new OrderController(orderService);

        CustomerOrder order = new CustomerOrder("Anik", "Tallinn");
        order.setStatus("DELIVERED");

        when(orderService.markOrderAsDelivered(1L)).thenReturn(order);

        OrderResponseDto result = orderController.markOrderAsDelivered(1L);

        assertEquals("DELIVERED", result.getStatus());

        verify(orderService).markOrderAsDelivered(1L);
    }

    @Test
    void orderControllerShouldDeleteOrder() {
        OrderService orderService = mock(OrderService.class);
        OrderController orderController = new OrderController(orderService);

        orderController.deleteOrder(1L);

        verify(orderService).deleteOrder(1L);
    }
}
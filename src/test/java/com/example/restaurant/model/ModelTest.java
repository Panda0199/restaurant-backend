package com.example.restaurant.model;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ModelTest {

    @Test
    void categoryShouldStoreValues() {
        Category category = new Category();
        category.setName("01. Special Chicken");

        assertNull(category.getId());
        assertEquals("01. Special Chicken", category.getName());

        Category categoryWithConstructor = new Category("02. Noodles");
        assertEquals("02. Noodles", categoryWithConstructor.getName());
    }

    @Test
    void foodItemShouldStoreValues() {
        Category category = new Category("03. Sides");

        FoodItem foodItem = new FoodItem();
        foodItem.setName("French Fries");
        foodItem.setDescription("Crispy golden fries");
        foodItem.setPrice(3.49);
        foodItem.setImageUrl("images/fries.png");
        foodItem.setCategory(category);

        assertNull(foodItem.getId());
        assertEquals("French Fries", foodItem.getName());
        assertEquals("Crispy golden fries", foodItem.getDescription());
        assertEquals(3.49, foodItem.getPrice());
        assertEquals("images/fries.png", foodItem.getImageUrl());
        assertEquals(category, foodItem.getCategory());

        FoodItem foodItemWithConstructor = new FoodItem(
                "Onion Rings",
                "Crispy onion rings",
                3.99,
                "images/onion-rings.png",
                category
        );

        assertEquals("Onion Rings", foodItemWithConstructor.getName());
        assertEquals("Crispy onion rings", foodItemWithConstructor.getDescription());
        assertEquals(3.99, foodItemWithConstructor.getPrice());
        assertEquals("images/onion-rings.png", foodItemWithConstructor.getImageUrl());
        assertEquals(category, foodItemWithConstructor.getCategory());
    }

    @Test
    void customerOrderShouldStoreValues() {
        CustomerOrder order = new CustomerOrder();
        order.setCustomerName("Anik");
        order.setCustomerAddress("Tallinn");
        order.setTotalPrice(16.47);
        order.setStatus("DELIVERED");

        assertNull(order.getId());
        assertEquals("Anik", order.getCustomerName());
        assertEquals("Tallinn", order.getCustomerAddress());
        assertEquals(16.47, order.getTotalPrice());
        assertEquals("DELIVERED", order.getStatus());
        assertNull(order.getCreatedAt());
        assertNotNull(order.getOrderItems());

        CustomerOrder orderWithConstructor = new CustomerOrder("Rajosree", "Mustamäe");
        assertEquals("Rajosree", orderWithConstructor.getCustomerName());
        assertEquals("Mustamäe", orderWithConstructor.getCustomerAddress());
        assertEquals("NEW", orderWithConstructor.getStatus());
        assertNotNull(orderWithConstructor.getCreatedAt());
    }

    @Test
    void customerOrderShouldStoreOrderItems() {
        Category category = new Category("04. Drinks");

        FoodItem foodItem = new FoodItem(
                "Sprite",
                "Lemon-lime drink",
                1.99,
                "images/sprite.png",
                category
        );

        CustomerOrder order = new CustomerOrder("Anik", "Tallinn");

        OrderItem orderItem = new OrderItem(
                2,
                3.98,
                order,
                foodItem
        );

        order.getOrderItems().add(orderItem);

        assertEquals(1, order.getOrderItems().size());
        assertEquals(orderItem, order.getOrderItems().get(0));
    }

    @Test
    void orderItemShouldStoreValues() {
        Category category = new Category("04. Drinks");

        FoodItem foodItem = new FoodItem(
                "Fanta",
                "Orange soft drink",
                1.99,
                "images/fanta.png",
                category
        );

        CustomerOrder order = new CustomerOrder("Anik", "Tallinn");

        OrderItem orderItem = new OrderItem();
        orderItem.setQuantity(3);
        orderItem.setItemPrice(5.97);
        orderItem.setCustomerOrder(order);
        orderItem.setFoodItem(foodItem);

        assertNull(orderItem.getId());
        assertEquals(3, orderItem.getQuantity());
        assertEquals(5.97, orderItem.getItemPrice());
        assertEquals(order, orderItem.getCustomerOrder());
        assertEquals(foodItem, orderItem.getFoodItem());

        OrderItem orderItemWithConstructor = new OrderItem(
                1,
                1.99,
                order,
                foodItem
        );

        assertEquals(1, orderItemWithConstructor.getQuantity());
        assertEquals(1.99, orderItemWithConstructor.getItemPrice());
        assertEquals(order, orderItemWithConstructor.getCustomerOrder());
        assertEquals(foodItem, orderItemWithConstructor.getFoodItem());
    }
}
package com.example.restaurant.dto;

import com.example.restaurant.model.OrderItem;

public class OrderItemResponseDto {

    private Long id;
    private int quantity;
    private double itemPrice;
    private String foodItemName;

    public OrderItemResponseDto(OrderItem item) {
        this.id = item.getId();
        this.quantity = item.getQuantity();
        this.itemPrice = item.getItemPrice();
        this.foodItemName = item.getFoodItem().getName();
    }

    public Long getId() {
        return id;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getItemPrice() {
        return itemPrice;
    }

    public String getFoodItemName() {
        return foodItemName;
    }
}
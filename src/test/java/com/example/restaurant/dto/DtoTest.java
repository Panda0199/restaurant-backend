package com.example.restaurant.dto;

import com.example.restaurant.model.Category;
import com.example.restaurant.model.CustomerOrder;
import com.example.restaurant.model.FoodItem;
import com.example.restaurant.model.OrderItem;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class DtoTest {

    @Test
    void orderItemRequestDtoShouldStoreValues() {
        OrderItemRequestDto dto = new OrderItemRequestDto();

        dto.setFoodItemId(1L);
        dto.setQuantity(2);

        assertEquals(1L, dto.getFoodItemId());
        assertEquals(2, dto.getQuantity());
    }

    @Test
    void createOrderRequestDtoShouldStoreValues() {
        OrderItemRequestDto item = new OrderItemRequestDto();
        item.setFoodItemId(1L);
        item.setQuantity(2);

        CreateOrderRequestDto dto = new CreateOrderRequestDto();
        dto.setCustomerName("Anik");
        dto.setCustomerAddress("Tallinn");
        dto.setItems(List.of(item));

        assertEquals("Anik", dto.getCustomerName());
        assertEquals("Tallinn", dto.getCustomerAddress());
        assertEquals(1, dto.getItems().size());
        assertEquals(1L, dto.getItems().get(0).getFoodItemId());
    }

    @Test
    void orderItemResponseDtoShouldMapFromOrderItem() {
        Category category = new Category("Drinks");

        FoodItem foodItem = new FoodItem(
                "Cocacola",
                "Classic Coca-Cola",
                1.99,
                "images/cocacola.png",
                category
        );

        CustomerOrder order = new CustomerOrder("Anik", "Tallinn");

        OrderItem orderItem = new OrderItem(
                2,
                3.98,
                order,
                foodItem
        );

        OrderItemResponseDto dto = new OrderItemResponseDto(orderItem);

        assertEquals(2, dto.getQuantity());
        assertEquals(3.98, dto.getItemPrice());
        assertEquals("Cocacola", dto.getFoodItemName());
    }

    @Test
    void orderResponseDtoShouldMapFromCustomerOrder() {
        Category category = new Category("Drinks");

        FoodItem foodItem = new FoodItem(
                "Sprite",
                "Lemon-lime drink",
                1.99,
                "images/sprite.png",
                category
        );

        CustomerOrder order = new CustomerOrder("Anik", "Tallinn");

        OrderItem orderItem = new OrderItem(
                1,
                1.99,
                order,
                foodItem
        );

        order.getOrderItems().add(orderItem);
        order.setTotalPrice(1.99);
        order.setStatus("NEW");

        OrderResponseDto dto = new OrderResponseDto(order);

        assertEquals("Anik", dto.getCustomerName());
        assertEquals("Tallinn", dto.getCustomerAddress());
        assertEquals(1.99, dto.getTotalPrice());
        assertEquals("NEW", dto.getStatus());
        assertEquals(1, dto.getOrderItems().size());
        assertEquals("Sprite", dto.getOrderItems().get(0).getFoodItemName());
    }
}
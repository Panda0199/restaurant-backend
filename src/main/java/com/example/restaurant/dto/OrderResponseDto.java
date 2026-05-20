package com.example.restaurant.dto;

import com.example.restaurant.model.CustomerOrder;
import com.example.restaurant.model.OrderItem;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class OrderResponseDto {

    private Long id;
    private String customerName;
    private String customerAddress;
    private double totalPrice;
    private String status;
    private LocalDateTime createdAt;
    private List<OrderItemResponseDto> orderItems = new ArrayList<>();

    public OrderResponseDto(CustomerOrder order) {
        this.id = order.getId();
        this.customerName = order.getCustomerName();
        this.customerAddress = order.getCustomerAddress();
        this.totalPrice = order.getTotalPrice();
        this.status = order.getStatus();
        this.createdAt = order.getCreatedAt();

        for (OrderItem item : order.getOrderItems()) {
            this.orderItems.add(new OrderItemResponseDto(item));
        }
    }

    public Long getId() {
        return id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getCustomerAddress() {
        return customerAddress;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public String getStatus() {
        return status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public List<OrderItemResponseDto> getOrderItems() {
        return orderItems;
    }
}
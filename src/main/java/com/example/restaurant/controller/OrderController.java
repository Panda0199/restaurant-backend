package com.example.restaurant.controller;

import com.example.restaurant.dto.CreateOrderRequestDto;
import com.example.restaurant.dto.OrderResponseDto;
import com.example.restaurant.model.CustomerOrder;
import com.example.restaurant.service.OrderService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public OrderResponseDto createOrder(@RequestBody CreateOrderRequestDto request) {
        CustomerOrder order = orderService.createOrder(request);
        return new OrderResponseDto(order);
    }

    @GetMapping
    public List<OrderResponseDto> getAllOrders() {
        return orderService.getAllOrders()
                .stream()
                .map(OrderResponseDto::new)
                .toList();
    }

    @PutMapping("/{id}/delivered")
    public OrderResponseDto markOrderAsDelivered(@PathVariable Long id) {
        CustomerOrder order = orderService.markOrderAsDelivered(id);
        return new OrderResponseDto(order);
    }

    @DeleteMapping("/{id}")
    public void deleteOrder(@PathVariable Long id) {
        orderService.deleteOrder(id);
    }
}
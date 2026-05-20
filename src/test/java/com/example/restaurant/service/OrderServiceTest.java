package com.example.restaurant.service;

import com.example.restaurant.dto.CreateOrderRequestDto;
import com.example.restaurant.dto.OrderItemRequestDto;
import com.example.restaurant.model.Category;
import com.example.restaurant.model.CustomerOrder;
import com.example.restaurant.model.FoodItem;
import com.example.restaurant.repository.CustomerOrderRepository;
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
class OrderServiceTest {

    @Mock
    private CustomerOrderRepository customerOrderRepository;

    @Mock
    private FoodItemRepository foodItemRepository;

    @InjectMocks
    private OrderService orderService;

    @Test
    void createOrderShouldCreateOrderWithCorrectTotalPrice() {
        Category category = new Category("04. Drinks");

        FoodItem foodItem = new FoodItem(
                "Cocacola",
                "Classic Coca-Cola",
                1.99,
                "images/cocacola.png",
                category
        );

        OrderItemRequestDto itemRequest = new OrderItemRequestDto();
        itemRequest.setFoodItemId(1L);
        itemRequest.setQuantity(2);

        CreateOrderRequestDto request = new CreateOrderRequestDto();
        request.setCustomerName("Anik");
        request.setCustomerAddress("Tallinn");
        request.setItems(List.of(itemRequest));

        when(foodItemRepository.findById(1L)).thenReturn(Optional.of(foodItem));
        when(customerOrderRepository.save(any(CustomerOrder.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        CustomerOrder result = orderService.createOrder(request);

        assertEquals("Anik", result.getCustomerName());
        assertEquals("Tallinn", result.getCustomerAddress());
        assertEquals(3.98, result.getTotalPrice(), 0.001);
        assertEquals("NEW", result.getStatus());
        assertEquals(1, result.getOrderItems().size());
        assertEquals(2, result.getOrderItems().get(0).getQuantity());
        assertEquals(3.98, result.getOrderItems().get(0).getItemPrice(), 0.001);

        verify(foodItemRepository).findById(1L);
        verify(customerOrderRepository).save(any(CustomerOrder.class));
    }

    @Test
    void createOrderShouldThrowExceptionWhenFoodItemNotFound() {
        OrderItemRequestDto itemRequest = new OrderItemRequestDto();
        itemRequest.setFoodItemId(99L);
        itemRequest.setQuantity(1);

        CreateOrderRequestDto request = new CreateOrderRequestDto();
        request.setCustomerName("Anik");
        request.setCustomerAddress("Tallinn");
        request.setItems(List.of(itemRequest));

        when(foodItemRepository.findById(99L)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class, () ->
                orderService.createOrder(request)
        );

        assertEquals("Food item not found", exception.getMessage());

        verify(foodItemRepository).findById(99L);
        verify(customerOrderRepository, never()).save(any(CustomerOrder.class));
    }

    @Test
    void getAllOrdersShouldReturnOrders() {
        CustomerOrder order = new CustomerOrder("Anik", "Tallinn");

        when(customerOrderRepository.findAll()).thenReturn(List.of(order));

        List<CustomerOrder> result = orderService.getAllOrders();

        assertEquals(1, result.size());
        assertEquals("Anik", result.get(0).getCustomerName());

        verify(customerOrderRepository).findAll();
    }

    @Test
    void markOrderAsDeliveredShouldUpdateStatus() {
        CustomerOrder order = new CustomerOrder("Anik", "Tallinn");

        when(customerOrderRepository.findById(1L)).thenReturn(Optional.of(order));
        when(customerOrderRepository.save(order)).thenReturn(order);

        CustomerOrder result = orderService.markOrderAsDelivered(1L);

        assertEquals("DELIVERED", result.getStatus());

        verify(customerOrderRepository).findById(1L);
        verify(customerOrderRepository).save(order);
    }

    @Test
    void markOrderAsDeliveredShouldThrowExceptionWhenOrderNotFound() {
        when(customerOrderRepository.findById(99L)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class, () ->
                orderService.markOrderAsDelivered(99L)
        );

        assertEquals("Order not found", exception.getMessage());

        verify(customerOrderRepository).findById(99L);
        verify(customerOrderRepository, never()).save(any(CustomerOrder.class));
    }

    @Test
    void deleteOrderShouldDeleteById() {
        orderService.deleteOrder(1L);

        verify(customerOrderRepository).deleteById(1L);
    }
}
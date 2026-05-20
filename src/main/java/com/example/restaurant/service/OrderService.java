package com.example.restaurant.service;

import com.example.restaurant.dto.CreateOrderRequestDto;
import com.example.restaurant.dto.OrderItemRequestDto;
import com.example.restaurant.model.CustomerOrder;
import com.example.restaurant.model.FoodItem;
import com.example.restaurant.model.OrderItem;
import com.example.restaurant.repository.CustomerOrderRepository;
import com.example.restaurant.repository.FoodItemRepository;
import com.example.restaurant.repository.OrderItemRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {

    private final CustomerOrderRepository customerOrderRepository;
    private final OrderItemRepository orderItemRepository;
    private final FoodItemRepository foodItemRepository;

    public OrderService(CustomerOrderRepository customerOrderRepository,
                        OrderItemRepository orderItemRepository,
                        FoodItemRepository foodItemRepository) {

        this.customerOrderRepository = customerOrderRepository;
        this.orderItemRepository = orderItemRepository;
        this.foodItemRepository = foodItemRepository;
    }

    public CustomerOrder createOrder(CreateOrderRequestDto request) {

        CustomerOrder customerOrder = new CustomerOrder(
                request.getCustomerName(),
                request.getCustomerAddress()
        );

        double totalPrice = 0;

        for (OrderItemRequestDto itemRequest : request.getItems()) {

            FoodItem foodItem = foodItemRepository.findById(itemRequest.getFoodItemId())
                    .orElseThrow(() -> new RuntimeException("Food item not found"));

            double itemTotal = foodItem.getPrice() * itemRequest.getQuantity();

            OrderItem orderItem = new OrderItem(
                    itemRequest.getQuantity(),
                    itemTotal,
                    customerOrder,
                    foodItem
            );

            customerOrder.getOrderItems().add(orderItem);

            totalPrice += itemTotal;
        }

        customerOrder.setTotalPrice(totalPrice);

        return customerOrderRepository.save(customerOrder);
    }

    public List<CustomerOrder> getAllOrders() {
        return customerOrderRepository.findAll();
    }

    public CustomerOrder markOrderAsDelivered(Long id) {
        CustomerOrder order = customerOrderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        order.setStatus("DELIVERED");

        return customerOrderRepository.save(order);
    }

    public void deleteOrder(Long id) {
        customerOrderRepository.deleteById(id);
    }
}
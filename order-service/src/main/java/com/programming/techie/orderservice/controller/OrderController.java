package com.programming.techie.orderservice.controller;

import com.programming.techie.orderservice.dto.OrderRequest;
import com.programming.techie.orderservice.model.Order;
import com.programming.techie.orderservice.repository.OrderRepository;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.reactive.function.client.WebClient;
import java.util.UUID;

@RestController
@RequestMapping("/api/order")
public class OrderController {

    private final OrderRepository orderRepository;
    private final WebClient.Builder webClientBuilder;

    // Manual Constructor Injection
    public OrderController(OrderRepository orderRepository, WebClient.Builder webClientBuilder) {
        this.orderRepository = orderRepository;
        this.webClientBuilder = webClientBuilder;
    }

    @PostMapping
    public String placeOrder(@RequestBody OrderRequest orderRequest) {
        Order order = new Order();
        order.setOrderNumber(UUID.randomUUID().toString());
        order.setOrderLineItemsList(orderRequest.getOrderLineItemsList());

        // 1. Get the SKU Code from the user's request (e.g., "iphone_15")
        String skuCode = orderRequest.getOrderLineItemsList().get(0).getSkuCode();

        // 2. Call Inventory Service: http://localhost:8082/api/inventory/{skuCode}
        Boolean isInStock = webClientBuilder.build().get()
                .uri("http://inventory-service/api/inventory/" + skuCode)
                .retrieve()
                .bodyToMono(Boolean.class)
                .block();

        // 3. Logic: Only save if stock exists
        if (isInStock) {
            orderRepository.save(order);
            return "Order Placed Successfully";
        } else {
            throw new IllegalArgumentException("Product is not in stock, please try again later");
        }
    }
}
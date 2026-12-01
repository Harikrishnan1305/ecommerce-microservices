package com.example.order_service.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClient;

import com.example.order_service.dto.OrderResponseDTO;
import com.example.order_service.dto.ProductDTO;
import com.example.order_service.entity.Order;
import com.example.order_service.repository.OrderRepository;

import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private WebClient.Builder webClientBuilder;

    // Place Order
    @PostMapping("/placeOrder")
    public Mono<ResponseEntity<OrderResponseDTO>> placeOrder(
            @RequestBody Order order) {

        return webClientBuilder.build()
                .get()
                .uri("http://localhost:8081/products/"
                        + order.getProductId())
                .retrieve()
                .bodyToMono(ProductDTO.class)
                .publishOn(Schedulers.boundedElastic())
                .map(productDTO -> {

                    // Calculate total price
                    double totalPrice =
                            order.getQuantity()
                            * productDTO.getPrice();

                    order.setTotalPrice(totalPrice);

                    // Save order in database
                    Order savedOrder =
                            orderRepository.save(order);

                    // Prepare response
                    OrderResponseDTO response =
                            new OrderResponseDTO();

                    response.setOrderId(savedOrder.getId());
                    response.setProductId(savedOrder.getProductId());
                    response.setQuantity(savedOrder.getQuantity());
                    response.setProductName(productDTO.getName());
                    response.setProductPrice(productDTO.getPrice());
                    response.setTotalPrice(totalPrice);

                    return ResponseEntity.ok(response);
                });
    }

    // Get All Orders
    @GetMapping
    public List<Order> getAllOrders() {

        return orderRepository.findAll();
    }

    // Get Order By ID
    @GetMapping("/{orderId}")
    public ResponseEntity<Order> getOrderById(
            @PathVariable("orderId") Long orderId) {

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException(
                        "Order not found with ID: " + orderId));

        return ResponseEntity.ok(order);
    }
}
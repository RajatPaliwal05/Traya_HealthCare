package com.traya.onboarding.controller;

import com.traya.onboarding.dto.order.request.OrderCreationRequest;
import com.traya.onboarding.dto.order.response.*;
import com.traya.onboarding.dto.user.UserPrincipal;
import com.traya.onboarding.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping
    public ResponseEntity<OrderCreationResponse> createOrder(@Valid @RequestBody OrderCreationRequest request) {
        try {
            var response = orderService.createOrder(request);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            throw new RuntimeException("Failed to create order: " + e.getMessage());
        }
    }

    @GetMapping("/{orderId}")
    public ResponseEntity<OrderDetailsResponse> getOrderDetails(@PathVariable Long orderId) {
        try {
            var response = orderService.getOrderDetails(orderId);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            throw new RuntimeException("Failed to fetch order details: " + e.getMessage());
        }
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<OrderListResponse> getUserOrders(@AuthenticationPrincipal UserPrincipal user, @RequestParam(defaultValue = "0") int page,
                                                           @RequestParam(defaultValue = "10") int size) {
        try {
            var response = orderService.getUserOrders(user.getId(), page, size);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            throw new RuntimeException("Failed to fetch user orders: " + e.getMessage());
        }
    }

    @PutMapping("/{orderId}/cancel")
    public ResponseEntity<OrderCancellationResponse> cancelOrder(@PathVariable Long orderId){
        try {
            var response = orderService.cancelOrder(orderId);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            throw new RuntimeException("Failed to cancel order: " + e.getMessage());
        }
    }

    @GetMapping("/{orderId}/tracking")
    public ResponseEntity<OrderTrackingResponse> trackOrder(@PathVariable Long orderId){
        try {
            var response = orderService.trackOrder(orderId);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            throw new RuntimeException("Failed to track order: " + e.getMessage());
        }
    }
}

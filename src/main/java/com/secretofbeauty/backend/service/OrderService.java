package com.secretofbeauty.backend.service;

import com.secretofbeauty.backend.model.*;
import com.secretofbeauty.backend.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private CartItemRepository cartItemRepository;

    @Autowired
    private UserRepository userRepository;

    // Get or create pending order for user
    public Order getPendingOrder(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Check if user has a pending order
        List<Order> userOrders = orderRepository.findByUserId(userId);
        Optional<Order> pendingOrder = userOrders.stream()
                .filter(order -> "TEMP".equals(order.getStatus()))
                .findFirst();

        if (pendingOrder.isPresent()) {
            return pendingOrder.get();
        } else {
            // Create new pending order
            Order newOrder = new Order(user, 0.0);
            newOrder.setStatus("TEMP");
            // Set shipping address from user
            String address = user.getCountry() + ", " + user.getCity();
            newOrder.setShippingAddress(address);
            return orderRepository.save(newOrder);
        }
    }

    @Transactional
    public Order createOrderFromCart(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<CartItem> cartItems = cartItemRepository.findByUserId(userId);

        if (cartItems.isEmpty()) {
            throw new RuntimeException("Cart is empty");
        }

        double totalAmount = cartItems.stream()
                .mapToDouble(item -> item.getProduct().getPrice() * item.getQuantity())
                .sum();

        Order order = new Order(user, totalAmount);
        order.setStatus("TEMP");
        // Set shipping address from user
        String address = user.getCountry() + ", " + user.getCity();
        order.setShippingAddress(address);
        order = orderRepository.save(order);

        for (CartItem cartItem : cartItems) {
            OrderItem orderItem = new OrderItem(
                    order,
                    cartItem.getProduct(),
                    cartItem.getQuantity(),
                    cartItem.getProduct().getPrice()
            );
            order.getOrderItems().add(orderItem);
        }

        order = orderRepository.save(order);

        // Clear cart after creating order
        cartItemRepository.deleteAll(cartItems);

        return order;
    }

    @Transactional
    public Order closePendingOrder(Long userId) {
        List<Order> userOrders = orderRepository.findByUserId(userId);
        Optional<Order> pendingOrder = userOrders.stream()
                .filter(order -> "TEMP".equals(order.getStatus()))
                .findFirst();

        if (pendingOrder.isEmpty()) {
            throw new RuntimeException("No pending order found");
        }

        Order order = pendingOrder.get();

        if (order.getOrderItems().isEmpty()) {
            throw new RuntimeException("Cannot close empty order");
        }

        order.setStatus("CLOSE");
        return orderRepository.save(order);
    }

    public List<Order> getUserOrders(Long userId) {
        return orderRepository.findByUserId(userId);
    }

    public Order getOrderById(Long orderId) {
        return orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));
    }
}
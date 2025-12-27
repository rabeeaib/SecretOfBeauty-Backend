package com.secretofbeauty.backend.service;

import com.secretofbeauty.backend.model.User;
import com.secretofbeauty.backend.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final CartItemRepository cartItemRepository;
    private final FavoriteRepository favoriteRepository;
    private final OrderRepository orderRepository;

    public User registerUser(User user) {
        // Check if email already exists
        Optional<User> existingUser = userRepository.findByEmail(user.getEmail());
        if (existingUser.isPresent()) {
            throw new RuntimeException("Email already registered!");
        }

        // Save user (in real app, encrypt password first!)
        return userRepository.save(user);
    }

    public User loginUser(String email, String password) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Invalid email or password!"));

        // Check password (in real app, use encrypted comparison!)
        if (!user.getPassword().equals(password)) {
            throw new RuntimeException("Invalid email or password!");
        }

        return user;
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    public Optional<User> getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    @Transactional
    public void deleteUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Delete user's cart items
        cartItemRepository.deleteByUserId(userId);

        // Delete user's favorites
        favoriteRepository.deleteByUserId(userId);

        // Delete user's orders (cascade will delete order items)
        List<com.secretofbeauty.backend.model.Order> orders = orderRepository.findByUserId(userId);
        orderRepository.deleteAll(orders);

        // Finally delete the user
        userRepository.delete(user);
    }
}
package com.secretofbeauty.backend.repository;

import com.secretofbeauty.backend.model.CartItem;
import com.secretofbeauty.backend.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CartItemRepository extends JpaRepository<CartItem, Long> {
    List<CartItem> findByUserId(Long userId);
    List<CartItem> findByUser(User user);
    void deleteByUserId(Long userId);
    void deleteByUser(User user);
}
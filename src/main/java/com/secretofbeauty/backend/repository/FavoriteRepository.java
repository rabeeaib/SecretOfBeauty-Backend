package com.secretofbeauty.backend.repository;

import com.secretofbeauty.backend.model.Favorite;
import com.secretofbeauty.backend.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FavoriteRepository extends JpaRepository<Favorite, Long> {
    List<Favorite> findByUser(User user);
    List<Favorite> findByUserId(Long userId);
    void deleteByUserAndProductId(User user, Long productId);
    void deleteByUserId(Long userId);
}
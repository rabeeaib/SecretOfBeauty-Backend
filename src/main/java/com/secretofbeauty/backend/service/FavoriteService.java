package com.secretofbeauty.backend.service;

import com.secretofbeauty.backend.model.Favorite;
import com.secretofbeauty.backend.model.Product;
import com.secretofbeauty.backend.model.User;
import com.secretofbeauty.backend.repository.FavoriteRepository;
import com.secretofbeauty.backend.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FavoriteService {

    private final FavoriteRepository favoriteRepository;
    private final ProductRepository productRepository;

    public List<Favorite> getUserFavorites(User user) {
        return favoriteRepository.findByUser(user);
    }

    public Favorite addToFavorites(User user, Long productId) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        Favorite favorite = new Favorite();
        favorite.setUser(user);
        favorite.setProduct(product);

        return favoriteRepository.save(favorite);
    }

    public void removeFromFavorites(Long favoriteId) {
        favoriteRepository.deleteById(favoriteId);
    }

    public void removeFromFavorites(User user, Long productId) {
        favoriteRepository.deleteByUserAndProductId(user, productId);
    }
}
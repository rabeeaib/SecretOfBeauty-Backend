package com.secretofbeauty.backend.controller;

import com.secretofbeauty.backend.model.Favorite;
import com.secretofbeauty.backend.service.FavoriteService;
import com.secretofbeauty.backend.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/favorites")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class FavoriteController {

    private final FavoriteService favoriteService;
    private final UserService userService;

    @GetMapping("/{userId}")
    public ResponseEntity<List<Favorite>> getUserFavorites(@PathVariable Long userId) {
        return userService.getUserById(userId)
                .map(user -> ResponseEntity.ok(favoriteService.getUserFavorites(user)))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Favorite> addToFavorites(@RequestBody Map<String, Long> request) {
        Long userId = request.get("userId");
        Long productId = request.get("productId");

        return userService.getUserById(userId)
                .map(user -> ResponseEntity.ok(favoriteService.addToFavorites(user, productId)))
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{favoriteId}")
    public ResponseEntity<Void> removeFromFavorites(@PathVariable Long favoriteId) {
        favoriteService.removeFromFavorites(favoriteId);
        return ResponseEntity.ok().build();
    }
}
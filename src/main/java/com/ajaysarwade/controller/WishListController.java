package com.ajaysarwade.controller;

import com.ajaysarwade.model.WishList;

import com.ajaysarwade.service.WishListService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/wishlist")
public class WishListController {

   private final WishListService wishListService;

    @PostMapping("/add")
    public ResponseEntity<?> addToWishlist(@RequestParam Long userId,
                                           @RequestParam Long movieId,
                                           @RequestParam(required = false) String notes) {
        WishList wishlist = wishListService.addToWishList(userId, movieId, notes);
        return ResponseEntity.ok(wishlist);
    }

    @GetMapping("/{userId}")
    public ResponseEntity<?> getWishlist(@PathVariable Long userId) {
        List<WishList> wishlist = wishListService.getUserWishList(userId);
        return ResponseEntity.ok(wishlist);
    }

    @DeleteMapping("/remove")
    public ResponseEntity<?> removeFromWishlist(@RequestParam Long userId,
                                                @RequestParam Long movieId) {
        wishListService.removeFromWishList(userId, movieId);
        return ResponseEntity.ok("Movie removed from wishlist.");
    }
}

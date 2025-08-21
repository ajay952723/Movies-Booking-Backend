package com.ajaysarwade.service;

import com.ajaysarwade.model.WishList;

import java.util.List;

public interface WishListService {

    WishList addToWishList(Long userId, Long movieId, String notes);

    void removeFromWishList(Long userId, Long movieId);

    List<WishList> getUserWishList(Long userId);


}

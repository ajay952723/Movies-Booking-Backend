package com.ajaysarwade.serviceimpl;

import com.ajaysarwade.model.Movie;
import com.ajaysarwade.model.User;
import com.ajaysarwade.model.WishList;
import com.ajaysarwade.repository.MovieRepository;
import com.ajaysarwade.repository.UserRepository;
import com.ajaysarwade.repository.WishListRepository;
import com.ajaysarwade.service.WishListService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class WishListServiceImpl implements WishListService {

    private final WishListRepository wishListRepository;
    private final UserRepository userRepository;
    private final MovieRepository movieRepository;


    @Override
    public WishList addToWishList(Long userId, Long movieId, String notes) {
        if(wishListRepository.findByUserIdAndMovieId(userId,movieId).isPresent()){
            throw new RuntimeException("Movie Already in WishList");
        }

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        Movie movie = movieRepository.findById(movieId)
                .orElseThrow(() -> new RuntimeException("Movie not found"));

        WishList wishlist = WishList.builder()
                .user(user)
                .movie(movie)
                .notes(notes)
                .build();

        return wishListRepository.save(wishlist);
    }

    @Override
    @Transactional
    public void removeFromWishList(Long userId, Long movieId) {
            wishListRepository.deleteByUserIdAndMovieId(userId,movieId);
    }

    @Override
    public List<WishList> getUserWishList(Long userId) {

        return wishListRepository.findByUserId(userId);
    }
}

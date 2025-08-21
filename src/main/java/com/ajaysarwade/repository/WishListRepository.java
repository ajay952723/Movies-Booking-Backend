package com.ajaysarwade.repository;

import com.ajaysarwade.model.WishList;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface WishListRepository extends JpaRepository<WishList,Long> {

    List<WishList> findByUserId(Long userId);

    Optional<WishList> findByUserIdAndMovieId(Long userId, Long moviesId);

    @Modifying
    @Transactional
    @Query("DELETE FROM WishList w WHERE w.user.id = :userId AND w.movie.id = :movieId")
    void deleteByUserIdAndMovieId(@Param("userId") Long userId, @Param("movieId") Long movieId);

}

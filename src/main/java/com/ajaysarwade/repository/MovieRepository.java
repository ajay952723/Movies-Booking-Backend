package com.ajaysarwade.repository;


import com.ajaysarwade.model.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovieRepository  extends JpaRepository<Movie,Long>{


}

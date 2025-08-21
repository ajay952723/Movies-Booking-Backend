package com.ajaysarwade.repository;

import com.ajaysarwade.model.Cart;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartRepository extends JpaRepository<Cart,Long> {
}

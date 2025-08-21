package com.ajaysarwade.controller;

import com.ajaysarwade.model.User;
import com.ajaysarwade.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user/profile")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/jwt")
    public ResponseEntity<User> findUserByJwtToken(@RequestHeader("Authorization") String jwtHeader) throws Exception {
        String jwt = jwtHeader.startsWith("Bearer ") ? jwtHeader.substring(7) : jwtHeader;
        User user = userService.findUserByJwtToken(jwt);
        return ResponseEntity.ok(user);
    }



}

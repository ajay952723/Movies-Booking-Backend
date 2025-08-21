package com.ajaysarwade.serviceimpl;

import com.ajaysarwade.config.JwtProvider;
import com.ajaysarwade.model.User;
import com.ajaysarwade.repository.UserRepository;
import com.ajaysarwade.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final JwtProvider jwtProvider;

    @Override
    public User findUserByJwtToken(String jwt) throws Exception {
        String email = jwtProvider.getEmailFromJwtToken(jwt);
        Optional<User> optionalUser = userRepository.findByEmail(email);
        return optionalUser.orElseThrow(() -> new Exception("User not found with email: " + email));
    }

    @Override
    public User findUserByEmail(String email) throws Exception {
        Optional<User> optionalUser = userRepository.findByEmail(email);
        return optionalUser.orElseThrow(() -> new Exception("User not found with email: " + email));
    }
}

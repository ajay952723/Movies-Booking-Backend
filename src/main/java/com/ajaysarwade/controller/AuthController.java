package com.ajaysarwade.controller;

import com.ajaysarwade.config.JwtProvider;
import com.ajaysarwade.domain.USER_ROLE;
import com.ajaysarwade.model.User;
import com.ajaysarwade.repository.UserRepository;
import com.ajaysarwade.request.LoginOtpRequest;
import com.ajaysarwade.request.LoginRequest;
import com.ajaysarwade.request.SignupRequest;
import com.ajaysarwade.request.UserRequest;
import com.ajaysarwade.response.ApiResponse;
import com.ajaysarwade.response.AuthResponse;
import com.ajaysarwade.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserRepository userRepository;
    private final AuthService authService;
    private final JwtProvider jwtProvider;

    @PostMapping("/signup")
    public ResponseEntity<AuthResponse> createUserHandle(@RequestBody SignupRequest request){
        String jwt = authService.createUser(request);
        AuthResponse authResponse = new AuthResponse();
        authResponse.setJwt(jwt);
        authResponse.setMessage("Register Success");
        authResponse.setRole(USER_ROLE.ROLE_USER);
        return ResponseEntity.ok(authResponse);
    }

    @PostMapping("/otp/send")
    public ResponseEntity<ApiResponse> sendOtpHandler(@RequestBody LoginOtpRequest req) throws Exception {
        authService.sendLoginOtp(req.getEmail(), req.getRole());

        ApiResponse response = new ApiResponse();
        response.setMessage("OTP sent successfully to " + req.getEmail());

        return ResponseEntity.ok(response);
    }

    @PostMapping("/signing")
    public ResponseEntity<AuthResponse> signingHandler(@RequestBody LoginRequest request) throws Exception {
        AuthResponse response = authService.signing(request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/clerk-login")
    public ResponseEntity<?> clerkLogin(@RequestBody UserRequest req) {
        Optional<User> userOpt = userRepository.findByExternalId(req.getId());

        User user = userOpt.orElseGet(() -> {
            User newUser = new User();
            newUser.setEmail(req.getEmail());
            newUser.setFirstName(req.getName());
            newUser.setExternalId(req.getId());
            newUser.setRole(USER_ROLE.ROLE_USER);
            return userRepository.save(newUser);
        });

        String jwt = jwtProvider.generateToken(user.getExternalId(), user.getRole());

        return ResponseEntity.ok(Map.of(
                "message", "User login successful",
                "token", jwt,
                "user", user
        ));
    }


}

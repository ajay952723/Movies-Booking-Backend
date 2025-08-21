package com.ajaysarwade.service;

import com.ajaysarwade.domain.USER_ROLE;
import com.ajaysarwade.request.LoginRequest;
import com.ajaysarwade.request.SignupRequest;
import com.ajaysarwade.response.AuthResponse;

public interface AuthService  {

    void sendLoginOtp(String email, USER_ROLE role) throws Exception;

    String createUser(SignupRequest req);

    AuthResponse signing(LoginRequest req) throws Exception;

}

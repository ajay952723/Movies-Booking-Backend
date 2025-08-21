package com.ajaysarwade.request;

import lombok.Data;

@Data
public class SignupRequest {
    private String email;
    private String otp;
    private String firstName;
    private String lastName;
}

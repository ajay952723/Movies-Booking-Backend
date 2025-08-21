package com.ajaysarwade.request;

import lombok.Data;

@Data
public class UserRequest {
    private String id;         // Clerk user id
    private String name;
    private String email;
    private String imageUrl;
}

package com.ajaysarwade.config;

public class JWT_CONSTANT {

    public static final String SECRET_KEY = "uE9jzGgxKQGZ1z3g9qTlWzKn5EC7F6EAv7nln9bVXRU=";

    // Standard HTTP Authorization header for Bearer token
    public static final String JWT_HEADER = "Authorization";

    // Private constructor to prevent instantiation
    private JWT_CONSTANT() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}

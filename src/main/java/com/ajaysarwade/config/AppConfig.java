package com.ajaysarwade.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Configuration
@EnableWebSecurity
public class AppConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .cors(cors -> cors.configurationSource(corsConfigurationSource()))
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth
                        // 🎬 Movies
                        .requestMatchers(HttpMethod.POST, "/api/movies/create").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/movies/**").permitAll()
                        .requestMatchers(HttpMethod.PUT, "/api/movies/**").permitAll()
                        .requestMatchers(HttpMethod.DELETE, "/api/movies/**").permitAll()

                        // 🎟 Movie Shows
                        .requestMatchers(HttpMethod.GET, "/api/movie-shows/**").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/movie-shows/**").permitAll()

                        // 🏙 Cities
                        .requestMatchers(HttpMethod.GET, "/api/cities/**").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/cities/**").permitAll()
                        .requestMatchers(HttpMethod.PUT, "/api/cities/**").permitAll()
                        .requestMatchers(HttpMethod.DELETE, "/api/cities/**").permitAll()

                        // 🎥 Cinema
                        .requestMatchers(HttpMethod.GET, "/api/cinema/**").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/cinema/**").permitAll()
                        .requestMatchers(HttpMethod.PUT, "/api/cinema/**").permitAll()
                        .requestMatchers(HttpMethod.DELETE, "/api/cinema/**").permitAll()

                        // 📺 Screen
                        .requestMatchers(HttpMethod.GET, "/api/screen/**").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/screen/**").permitAll()
                        .requestMatchers(HttpMethod.PUT, "/api/screen/**").permitAll()
                        .requestMatchers(HttpMethod.DELETE, "/api/screen/**").permitAll()

                        // 💺 Seats
                        .requestMatchers(HttpMethod.GET, "/api/seats/**").permitAll()

                        // 📦 Orders
                        .requestMatchers(HttpMethod.GET, "/api/orders/**").permitAll()

                        // 📌 Bookings — GET allowed, POST requires authentication
                        .requestMatchers(HttpMethod.GET, "/api/bookings/**").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/bookings/**").permitAll()
                        .requestMatchers(HttpMethod.PUT, "/api/bookings/**").authenticated()

                        .requestMatchers(HttpMethod.POST, "/api/payment/**").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/payment/**").permitAll()

                        // 🔑 Auth
                        .requestMatchers(HttpMethod.POST, "/api/auth/**").permitAll()

                        .requestMatchers(HttpMethod.GET, "/api/admin/**").permitAll()

                        // Any other request → must be logged in
                        .anyRequest().authenticated()
                )
                .addFilterBefore(new ClerkTokenValidator(), BasicAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration cfg = new CorsConfiguration();
        cfg.setAllowedOrigins(List.of("http://localhost:5173"));
        cfg.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "PATCH", "OPTIONS"));
        cfg.setAllowedHeaders(List.of("*"));
        cfg.setAllowCredentials(true);
        cfg.setExposedHeaders(List.of("Authorization"));
        cfg.setMaxAge(3600L);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", cfg);
        return source;
    }


    @Bean
    public JwtTokenValidator jwtTokenValidator() {
        return new JwtTokenValidator();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}

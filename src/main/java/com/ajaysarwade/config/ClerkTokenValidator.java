package com.ajaysarwade.config;

import com.nimbusds.jose.JWSVerifier;
import com.nimbusds.jose.crypto.RSASSAVerifier;
import com.nimbusds.jose.jwk.JWK;
import com.nimbusds.jose.jwk.JWKSet;
import com.nimbusds.jose.jwk.RSAKey;
import com.nimbusds.jwt.SignedJWT;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.net.URL;
import java.text.ParseException;
import java.util.Collections;

public class ClerkTokenValidator extends OncePerRequestFilter {

    private static final String CLERK_ISSUER = "https://stirling-hen-82.clerk.accounts.dev";
    private static final String JWKS_URL = CLERK_ISSUER + "/.well-known/jwks.json";

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        String authHeader = request.getHeader("Authorization");

        // ✅ Skip validation if token is missing
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        try {
            SignedJWT signedJWT = SignedJWT.parse(authHeader.substring(7));
            JWKSet jwkSet = JWKSet.load(new URL(JWKS_URL));
            JWK key = jwkSet.getKeyByKeyId(signedJWT.getHeader().getKeyID());

            if (key == null) throw new ServletException("Public key not found");

            JWSVerifier verifier = new RSASSAVerifier((RSAKey) key);
            if (!signedJWT.verify(verifier)) {
                throw new ServletException("JWT signature verification failed");
            }

            String email = signedJWT.getJWTClaimsSet().getStringClaim("email");

            UsernamePasswordAuthenticationToken authentication =
                    new UsernamePasswordAuthenticationToken(email, null, Collections.emptyList());

            SecurityContextHolder.getContext().setAuthentication(authentication);

        } catch (Exception e) {
            throw new ServletException("JWT validation failed", e);
        }

        filterChain.doFilter(request, response);
    }

}

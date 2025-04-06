package com.restaurantservice.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Collections;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    @Value("${jwt.secret}")
    private String jwtSecret;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {

        String header = request.getHeader("Authorization");

        if (header != null && header.startsWith("Bearer ")) {
            String token = header.substring(7);

            if (jwtSecret == null || jwtSecret.isBlank()) {
                System.out.println("🚨 JWT secret is missing or empty!");
                response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "JWT secret key is not configured.");
                return;
            }

            try {
                //System.out.println("🔐 Verifying JWT: " + token);

                Claims claims = Jwts.parserBuilder()
                        .setSigningKey(Keys.hmacShaKeyFor(jwtSecret.getBytes(StandardCharsets.UTF_8)))
                        .build()
                        .parseClaimsJws(token)
                        .getBody();

                String username = claims.get("http://schemas.xmlsoap.org/ws/2005/05/identity/claims/name", String.class);
                String role = claims.get("http://schemas.microsoft.com/ws/2008/06/identity/claims/role", String.class);

                //System.out.println("✅ Token valid. User: " + username + " | Role: " + role);

                UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(
                        username,
                        null,
                        Collections.singletonList(new SimpleGrantedAuthority("ROLE_" + role))
                );

                SecurityContextHolder.getContext().setAuthentication(auth);

            } catch (Exception e) {
                System.out.println("❌ JWT validation failed: " + e.getMessage());
                response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Invalid or expired JWT Token.");
                return;
            }
        } else {
            System.out.println("ℹ️ No Authorization header found.");
        }

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        //System.out.println("🔎 Final Authentication object: " + auth);

        filterChain.doFilter(request, response);
    }
}

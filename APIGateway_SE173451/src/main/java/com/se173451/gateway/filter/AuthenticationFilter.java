package com.se173451.gateway.filter;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;

@Component
@Slf4j
public class AuthenticationFilter extends AbstractGatewayFilterFactory<AuthenticationFilter.Config> {

    @Value("${jwt.secret}")
    private String secret;

    public AuthenticationFilter() {
        super(Config.class);
        log.info("=== AuthenticationFilter Bean Created ===");
    }

    @Override
    public GatewayFilter apply(Config config) {
        return (exchange, chain) -> {
            String path = exchange.getRequest().getURI().getPath();
            String method = exchange.getRequest().getMethod().toString();

            log.info("=== AuthenticationFilter Applied - Path: {}, Method: {} ===", path, method);

            // Public endpoints
            if (path.startsWith("/api/auth/") ||
                    (path.equals("/api/blindboxes") && method.equals("GET"))) {
                log.info("Public endpoint detected, skipping authentication");
                return chain.filter(exchange);
            }

            String authorization = exchange.getRequest().getHeaders().getFirst("Authorization");
            log.info("Authorization header: {}", authorization != null ? "Bearer ***" : "null");

            if (authorization == null || !authorization.startsWith("Bearer ")) {
                log.warn("No valid Authorization header found");
                exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
                return exchange.getResponse().setComplete();
            }

            String token = authorization.substring(7);

            try {
                if (!isValidToken(token)) {
                    log.warn("Token validation failed");
                    exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
                    return exchange.getResponse().setComplete();
                }

                int role = extractRole(token);
                String email = extractEmail(token);

                ServerHttpRequest modifiedRequest = exchange.getRequest().mutate()
                        .header("X-User-Role", String.valueOf(role))
                        .header("X-User-Email", email)
                        .build();

                log.info("✅ Token validated - User: {}, Role: {}", email, role);

                return chain.filter(exchange.mutate().request(modifiedRequest).build());

            } catch (Exception e) {
                log.error("❌ Token validation error: {}", e.getMessage(), e);
                exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
                return exchange.getResponse().setComplete();
            }
        };
    }

    private SecretKey getSigningKey() {
        byte[] keyBytes = secret.getBytes(StandardCharsets.UTF_8);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    private boolean isValidToken(String token) {
        try {
            Jwts.parser()
                    .setSigningKey(getSigningKey())
                    .parseClaimsJws(token);
            return true;
        } catch (Exception e) {
            log.error("Token parsing failed: {}", e.getMessage());
            return false;
        }
    }

    private int extractRole(String token) {
        return Jwts.parser()
                .setSigningKey(getSigningKey())
                .parseClaimsJws(token)
                .getBody()
                .get("role", Integer.class);
    }

    private String extractEmail(String token) {
        return Jwts.parser()
                .setSigningKey(getSigningKey())
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }

    public static class Config {
    }
}

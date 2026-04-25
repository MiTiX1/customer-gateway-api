package io.github.mitix1.astramoneta.customer.gateway.auth;

import io.github.mitix1.astramoneta.customer.gateway.ports.outbound.TokenProvider;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.Claims;
import jakarta.annotation.PostConstruct;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.UUID;

@Component
public class TokenJwtProvider implements TokenProvider {

  private static final String USER_ID_CLAIM = "userId";

  @Value("${jwt.secret}")
  private String secret;

  @Value("${jwt.access-token-expiration}")
  private long accessTokenExpiration;

  @Value("${jwt.refresh-token-expiration}")
  private long refreshTokenExpiration;

  private SecretKey secretKey;

  @PostConstruct
  public void init() {
    this.secretKey = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
  }

  @Override
  public String generateAccessToken(UUID userId, String email) {
    return Jwts.builder()
        .subject(email)
        .claim(USER_ID_CLAIM, userId.toString())
        .issuedAt(new Date())
        .expiration(new Date(System.currentTimeMillis() + accessTokenExpiration))
        .signWith(secretKey)
        .compact();
  }

  @Override
  public String generateRefreshToken(UUID userId) {
    return Jwts.builder()
        .subject(userId.toString())
        .claim(USER_ID_CLAIM, userId.toString())
        .issuedAt(new Date())
        .expiration(new Date(System.currentTimeMillis() + refreshTokenExpiration))
        .signWith(secretKey)
        .compact();
  }

  @Override
  public UUID extractUserId(String token) {
    return UUID.fromString(
        parseClaims(token).get(USER_ID_CLAIM, String.class)
    );
  }

  @Override
  public String extractEmail(String token) {
    return parseClaims(token).getSubject();
  }

  @Override
  public boolean isTokenValid(String token) {
    try {
      parseClaims(token);
      return true;
    } catch (JwtException | IllegalArgumentException e) {
      return false;
    }
  }

  private Claims parseClaims(String token) {
    return Jwts.parser()
        .verifyWith(secretKey)
        .build()
        .parseSignedClaims(token)
        .getPayload();
  }
}

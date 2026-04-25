package io.github.mitix1.astramoneta.customer.gateway.ports.outbound;

import java.util.UUID;

public interface TokenProvider {
  String generateAccessToken(UUID userId, String email);
  String generateRefreshToken(UUID userId);
  UUID extractUserId(String token);
  String extractEmail(String token);
  boolean isTokenValid(String token);
}

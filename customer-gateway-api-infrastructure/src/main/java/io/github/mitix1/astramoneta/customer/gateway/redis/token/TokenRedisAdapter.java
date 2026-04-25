package io.github.mitix1.astramoneta.customer.gateway.redis.token;

import io.github.mitix1.astramoneta.customer.gateway.ports.outbound.TokenRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class TokenRedisAdapter implements TokenRepository {

  private static final String REFRESH_TOKEN_PREFIX = "refresh_token:";

  private final StringRedisTemplate redisTemplate;

  @Value("${jwt.refresh-token-expiration}")
  private long refreshTokenExpiration;

  @Override
  public void saveRefreshToken(UUID userId, String refreshToken) {
    redisTemplate.opsForValue().set(
        key(userId),
        refreshToken,
        Duration.ofMillis(refreshTokenExpiration)
    );
  }

  @Override
  public Optional<String> findRefreshToken(UUID userId) {
    String token = redisTemplate.opsForValue().get(key(userId));
    return Optional.ofNullable(token);
  }

  @Override
  public void deleteRefreshToken(UUID userId) {
    redisTemplate.delete(key(userId));
  }

  private String key(UUID userId) {
    return REFRESH_TOKEN_PREFIX + userId;
  }
}

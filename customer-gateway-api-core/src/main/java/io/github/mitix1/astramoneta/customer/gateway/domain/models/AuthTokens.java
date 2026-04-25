package io.github.mitix1.astramoneta.customer.gateway.domain.models;

public record AuthTokens(
    String accessToken,
    String refreshToken
) {}

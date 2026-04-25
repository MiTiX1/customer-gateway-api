package io.github.mitix1.astramoneta.customer.gateway.auth.inbound.rest.dtos.responses;

public record AuthResponse(
    String accessToken,
    String refreshToken
) {}

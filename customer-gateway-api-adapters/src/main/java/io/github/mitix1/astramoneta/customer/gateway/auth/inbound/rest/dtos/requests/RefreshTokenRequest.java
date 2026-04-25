package io.github.mitix1.astramoneta.customer.gateway.auth.inbound.rest.dtos.requests;

import jakarta.validation.constraints.NotBlank;

public record RefreshTokenRequest(
    @NotBlank(message = "Refresh token is required")
    String refreshToken
) {}

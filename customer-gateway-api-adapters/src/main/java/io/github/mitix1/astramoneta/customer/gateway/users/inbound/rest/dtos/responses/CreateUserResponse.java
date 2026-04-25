package io.github.mitix1.astramoneta.customer.gateway.users.inbound.rest.dtos.responses;

import java.time.Instant;
import java.util.UUID;

public record CreateUserResponse(
    UUID id,
    String firstName,
    String lastName,
    String email,
    String phoneNumber,
    String status,
    Instant createdAt
) {}

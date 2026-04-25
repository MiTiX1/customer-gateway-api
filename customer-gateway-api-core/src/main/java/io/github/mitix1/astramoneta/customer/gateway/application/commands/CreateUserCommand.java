package io.github.mitix1.astramoneta.customer.gateway.application.commands;

public record CreateUserCommand(
    String firstName,
    String lastName,
    String email,
    String phoneNumber
) {}

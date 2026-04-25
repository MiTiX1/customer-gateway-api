package io.github.mitix1.astramoneta.customer.gateway.application.commands;

public record RegisterCommand(
    String firstName,
    String lastName,
    String email,
    String phoneNumber,
    String password
) {}

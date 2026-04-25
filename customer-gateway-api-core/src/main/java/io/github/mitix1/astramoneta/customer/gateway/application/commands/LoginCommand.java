package io.github.mitix1.astramoneta.customer.gateway.application.commands;

public record LoginCommand(
    String email,
    String password
) {}

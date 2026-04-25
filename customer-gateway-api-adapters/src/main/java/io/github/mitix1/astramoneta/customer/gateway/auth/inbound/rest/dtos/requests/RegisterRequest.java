package io.github.mitix1.astramoneta.customer.gateway.auth.inbound.rest.dtos.requests;

import io.github.mitix1.astramoneta.customer.gateway.shared.inbound.rest.validation.ValidPassword;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record RegisterRequest(

    @NotBlank(message = "First name is required")
    @Size(max = 255, message = "First name cannot exceed 255 characters")
    String firstName,

    @NotBlank(message = "Last name is required")
    @Size(max = 255, message = "Last name cannot exceed 255 characters")
    String lastName,

    @NotBlank(message = "Email is required")
    @Email(message = "Email must be valid")
    String email,

    @Pattern(regexp = "^\\+?[0-9]{7,15}$", message = "Phone number must be valid")
    String phoneNumber,

    @NotBlank(message = "Password is required")
    @ValidPassword
    String password
) {}

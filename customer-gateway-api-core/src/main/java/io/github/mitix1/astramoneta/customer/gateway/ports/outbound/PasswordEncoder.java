package io.github.mitix1.astramoneta.customer.gateway.ports.outbound;

public interface PasswordEncoder {
  String encode(String rawPassword);
  boolean matches(String rawPassword, String encodedPassword);
}

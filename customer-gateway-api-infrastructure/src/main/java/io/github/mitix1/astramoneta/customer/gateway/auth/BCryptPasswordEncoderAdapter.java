package io.github.mitix1.astramoneta.customer.gateway.auth;

import io.github.mitix1.astramoneta.customer.gateway.ports.outbound.PasswordEncoder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class BCryptPasswordEncoderAdapter implements PasswordEncoder {

  private final BCryptPasswordEncoder bcrypt = new BCryptPasswordEncoder();

  @Override
  public String encode(String rawPassword) {
    return bcrypt.encode(rawPassword);
  }

  @Override
  public boolean matches(String rawPassword, String encodedPassword) {
    return bcrypt.matches(rawPassword, encodedPassword);
  }
}

package io.github.mitix1.astramoneta.customer.gateway.config;

import io.github.mitix1.astramoneta.customer.gateway.application.services.UserService;
import io.github.mitix1.astramoneta.customer.gateway.persistence.users.UserJpaRepository;
import io.github.mitix1.astramoneta.customer.gateway.persistence.users.UserPersistenceAdapter;
import io.github.mitix1.astramoneta.customer.gateway.ports.outbound.UserRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UserConfig {

  @Bean
  public UserService userService(UserRepository userRepository) {
    return new UserService(userRepository);
  }

  @Bean
  public UserPersistenceAdapter userPersistenceAdapter(UserJpaRepository userJpaRepository) {
    return new UserPersistenceAdapter(userJpaRepository);
  }
}

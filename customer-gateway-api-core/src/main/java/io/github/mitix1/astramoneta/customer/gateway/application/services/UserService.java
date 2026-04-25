package io.github.mitix1.astramoneta.customer.gateway.application.services;

import io.github.mitix1.astramoneta.customer.gateway.application.commands.CreateUserCommand;
import io.github.mitix1.astramoneta.customer.gateway.domain.exceptions.DuplicateEmailException;
import io.github.mitix1.astramoneta.customer.gateway.domain.exceptions.UserNotFoundException;
import io.github.mitix1.astramoneta.customer.gateway.domain.models.User;
import io.github.mitix1.astramoneta.customer.gateway.ports.inbound.CreateUserUseCase;
import io.github.mitix1.astramoneta.customer.gateway.ports.inbound.GetUserUseCase;
import io.github.mitix1.astramoneta.customer.gateway.ports.outbound.UserRepository;
import lombok.RequiredArgsConstructor;

import java.util.UUID;

@RequiredArgsConstructor
public class UserService implements CreateUserUseCase, GetUserUseCase {

  private final UserRepository userRepository;

  @Override
  public User create(CreateUserCommand command) {
    if (userRepository.existsByEmail(command.email())) {
      throw new DuplicateEmailException(command.email());
    }

    User user = User.create(
        command.firstName(),
        command.lastName(),
        command.email(),
        command.phoneNumber()
    );

    return userRepository.save(user);
  }

  @Override
  public User getById(UUID id) {
    return userRepository.findById(id)
        .orElseThrow(() -> new UserNotFoundException(id));
  }
}

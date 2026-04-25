package io.github.mitix1.astramoneta.customer.gateway.application.services;

import io.github.mitix1.astramoneta.customer.gateway.application.commands.CreateUserCommand;
import io.github.mitix1.astramoneta.customer.gateway.domain.exceptions.UserNotFoundException;
import io.github.mitix1.astramoneta.customer.gateway.domain.models.User;
import io.github.mitix1.astramoneta.customer.gateway.domain.models.UserStatus;
import io.github.mitix1.astramoneta.customer.gateway.ports.outbound.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {

  @Mock
  private UserRepository userRepository;
  private UserService userService;

  @BeforeEach
  void setUp() { userService = new UserService(userRepository); }

  @Test
  void shouldReturnUser_whenUserExists() {
    UUID id = UUID.randomUUID();
    User user = mock(User.class);

    when(userRepository.findById(id)).thenReturn(Optional.of(user));

    User result = userService.getById(id);

    assertEquals(user, result);
    verify(userRepository).findById(id);
  }

  @Test
  void shouldThrowException_whenUserNotFound() {
    UUID id = UUID.randomUUID();

    when(userRepository.findById(id)).thenReturn(Optional.empty());

    assertThrows(UserNotFoundException.class, () -> {
      userService.getById(id);
    });

    verify(userRepository).findById(id);
  }

  @Test
  void create_shouldReturnUserWithCorrectFields() {
    CreateUserCommand command = new CreateUserCommand(
        "Firstname",
        "Lastname",
        "email@mail.com",
        "+33600000000"
    );

    when(userRepository.save(any(User.class)))
        .thenAnswer(inv -> inv.getArgument(0));

    User user = userService.create(command);

    assertThat(user).isNotNull();
    assertThat(user.getId()).isNotNull();
    assertThat(user.getStatus()).isEqualTo(UserStatus.ACTIVE);
    assertThat(user.getCreatedAt()).isNotNull();
    assertThat(user.getFirstName()).isEqualTo(command.firstName());
    assertThat(user.getLastName()).isEqualTo(command.lastName());
    assertThat(user.getEmail()).isEqualTo(command.email());
    assertThat(user.getPhoneNumber()).isEqualTo(command.phoneNumber());
    verify(userRepository).save(any(User.class));
  }
}

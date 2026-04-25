package io.github.mitix1.astramoneta.customer.gateway.users.inbound.rest.mappers;

import io.github.mitix1.astramoneta.customer.gateway.application.commands.CreateUserCommand;
import io.github.mitix1.astramoneta.customer.gateway.domain.models.User;
import io.github.mitix1.astramoneta.customer.gateway.users.inbound.rest.dtos.requests.CreateUserRequest;
import io.github.mitix1.astramoneta.customer.gateway.users.inbound.rest.dtos.responses.CreateUserResponse;
import io.github.mitix1.astramoneta.customer.gateway.users.inbound.rest.dtos.responses.GetUserResponse;

public class UserRestMapper {

  private UserRestMapper() {}

  public static CreateUserCommand toCommand(CreateUserRequest request) {
    return new CreateUserCommand(
        request.firstName(),
        request.lastName(),
        request.email(),
        request.phoneNumber()
    );
  }

  public static CreateUserResponse toCreateResponse(User user) {
    return new CreateUserResponse(
        user.getId(),
        user.getFirstName(),
        user.getLastName(),
        user.getEmail(),
        user.getPhoneNumber(),
        user.getStatus().name(),
        user.getCreatedAt()
    );
  }

  public static GetUserResponse toGetResponse(User user) {
    return new GetUserResponse(
        user.getId(),
        user.getFirstName(),
        user.getLastName(),
        user.getEmail(),
        user.getPhoneNumber(),
        user.getStatus().name(),
        user.getCreatedAt()
    );
  }
}

package io.github.mitix1.astramoneta.customer.gateway.users.inbound.rest.controllers;

import io.github.mitix1.astramoneta.customer.gateway.domain.models.User;
import io.github.mitix1.astramoneta.customer.gateway.ports.inbound.CreateUserUseCase;
import io.github.mitix1.astramoneta.customer.gateway.ports.inbound.GetUserUseCase;
import io.github.mitix1.astramoneta.customer.gateway.users.inbound.rest.dtos.requests.CreateUserRequest;
import io.github.mitix1.astramoneta.customer.gateway.users.inbound.rest.dtos.responses.CreateUserResponse;
import io.github.mitix1.astramoneta.customer.gateway.users.inbound.rest.dtos.responses.GetUserResponse;
import io.github.mitix1.astramoneta.customer.gateway.users.inbound.rest.mappers.UserRestMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

  private final CreateUserUseCase createUserUseCase;
  private final GetUserUseCase getUserUseCase;

  @PostMapping
  public ResponseEntity<CreateUserResponse> create(@Valid @RequestBody CreateUserRequest request) {
    User user = createUserUseCase.create(UserRestMapper.toCommand(request));
    return ResponseEntity.status(HttpStatus.CREATED).body(UserRestMapper.toCreateResponse(user));
  }

  @GetMapping("/{id}")
  public ResponseEntity<GetUserResponse> getById(@PathVariable UUID id) {
    User user = getUserUseCase.getById(id);
    return ResponseEntity.ok(UserRestMapper.toGetResponse(user));
  }
}

package io.github.mitix1.astramoneta.customer.gateway.accounts.inbound.rest.controllers;

import io.github.mitix1.astramoneta.customer.gateway.accounts.inbound.rest.dtos.requests.CreateAccountRequest;
import io.github.mitix1.astramoneta.customer.gateway.accounts.inbound.rest.dtos.responses.CreateAccountResponse;
import io.github.mitix1.astramoneta.customer.gateway.accounts.inbound.rest.dtos.responses.GetAccountResponse;
import io.github.mitix1.astramoneta.customer.gateway.accounts.inbound.rest.dtos.responses.GetAccountsResponse;
import io.github.mitix1.astramoneta.customer.gateway.accounts.inbound.rest.mappers.AccountRestMapper;
import io.github.mitix1.astramoneta.customer.gateway.domain.models.Account;
import io.github.mitix1.astramoneta.customer.gateway.ports.inbound.CreateAccountUseCase;
import io.github.mitix1.astramoneta.customer.gateway.ports.inbound.GetAccountUseCase;
import io.github.mitix1.astramoneta.customer.gateway.ports.inbound.GetAccountsUseCase;
import io.github.mitix1.astramoneta.customer.gateway.ports.outbound.BalanceClient;
import io.github.mitix1.astramoneta.customer.gateway.shared.inbound.rest.security.AuthenticatedUserProvider;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/accounts")
@RequiredArgsConstructor
public class AccountController {

  private final CreateAccountUseCase createAccountUseCase;
  private final GetAccountUseCase getAccountUseCase;
  private final GetAccountsUseCase getAccountsUseCase;
  private final BalanceClient balanceClient;
  private final AuthenticatedUserProvider authenticatedUserProvider;

  @PostMapping
  public ResponseEntity<CreateAccountResponse> create(@Valid @RequestBody CreateAccountRequest request) {
    UUID userId = authenticatedUserProvider.getCurrentUserId();
    Account account = createAccountUseCase.create(AccountRestMapper.toCommand(request, userId));
    return ResponseEntity.status(HttpStatus.CREATED).body(AccountRestMapper.toCreateResponse(account));
  }

  @GetMapping("/{id}")
  public ResponseEntity<GetAccountResponse> getById(@PathVariable UUID id) {
    UUID userId = authenticatedUserProvider.getCurrentUserId();
    Account account = getAccountUseCase.getById(id, userId);
    BigDecimal balance = balanceClient.getBalance(account.getId());
    return ResponseEntity.ok(AccountRestMapper.toGetResponse(account, balance));
  }

  @GetMapping
  public ResponseEntity<List<GetAccountsResponse>> getAll() {
    UUID userId = authenticatedUserProvider.getCurrentUserId();
    List<GetAccountsResponse> accounts = getAccountsUseCase.getByUserId(userId)
        .stream()
        .map(account -> AccountRestMapper.toGetAccountsResponse(
            account,
            balanceClient.getBalance(account.getId())
        ))
        .toList();
    return ResponseEntity.ok(accounts);
  }
}

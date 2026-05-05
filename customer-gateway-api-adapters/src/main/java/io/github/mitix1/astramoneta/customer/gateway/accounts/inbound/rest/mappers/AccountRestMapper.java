package io.github.mitix1.astramoneta.customer.gateway.accounts.inbound.rest.mappers;

import io.github.mitix1.astramoneta.customer.gateway.accounts.inbound.rest.dtos.requests.CreateAccountRequest;
import io.github.mitix1.astramoneta.customer.gateway.accounts.inbound.rest.dtos.responses.CreateAccountResponse;
import io.github.mitix1.astramoneta.customer.gateway.accounts.inbound.rest.dtos.responses.GetAccountResponse;
import io.github.mitix1.astramoneta.customer.gateway.accounts.inbound.rest.dtos.responses.GetAccountsResponse;
import io.github.mitix1.astramoneta.customer.gateway.application.commands.CreateAccountCommand;
import io.github.mitix1.astramoneta.customer.gateway.domain.models.Account;

import java.math.BigDecimal;
import java.util.UUID;

public class AccountRestMapper {

  private AccountRestMapper() {}

  public static CreateAccountCommand toCommand(CreateAccountRequest request, UUID userId) {
    return new CreateAccountCommand(
        userId,
        request.name(),
        request.currency()
    );
  }

  public static CreateAccountResponse toCreateResponse(Account account) {
    return new CreateAccountResponse(
        account.getId(),
        account.getUserId(),
        account.getName(),
        account.getCurrency().name(),
        account.getCreatedAt()
    );
  }

  public static GetAccountResponse toGetResponse(Account account, BigDecimal balance) {
    return new GetAccountResponse(
        account.getId(),
        account.getUserId(),
        account.getName(),
        account.getCurrency().name(),
        balance,
        account.getCreatedAt()
    );
  }

  public static GetAccountsResponse toGetAccountsResponse(Account account, BigDecimal balance) {
    return new GetAccountsResponse(
        account.getId(),
        account.getUserId(),
        account.getName(),
        account.getCurrency().name(),
        balance,
        account.getCreatedAt()
    );
  }
}

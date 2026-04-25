package io.github.mitix1.astramoneta.customer.gateway.shared.inbound.rest.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.passay.*;

import java.util.List;

public class PasswordValidator implements ConstraintValidator<ValidPassword, String> {

  @Override
  public boolean isValid(String password, ConstraintValidatorContext context) {
    if (password == null) return false;

    org.passay.PasswordValidator validator = new org.passay.PasswordValidator(List.of(
        new LengthRule(8, 128),
        new CharacterRule(EnglishCharacterData.UpperCase, 1),
        new CharacterRule(EnglishCharacterData.LowerCase, 1),
        new CharacterRule(EnglishCharacterData.Digit, 1),
        new CharacterRule(EnglishCharacterData.Special, 1),
        new WhitespaceRule()
    ));

    RuleResult result = validator.validate(new PasswordData(password));

    if (result.isValid()) return true;

    context.disableDefaultConstraintViolation();
    context.buildConstraintViolationWithTemplate(
        String.join(", ", validator.getMessages(result))
    ).addConstraintViolation();

    return false;
  }
}

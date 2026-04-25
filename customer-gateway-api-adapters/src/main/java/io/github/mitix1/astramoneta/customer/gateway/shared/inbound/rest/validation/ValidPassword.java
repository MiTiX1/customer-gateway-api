package io.github.mitix1.astramoneta.customer.gateway.shared.inbound.rest.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = PasswordValidator.class)
@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidPassword {
  String message() default "Password does not meet the requirements";
  Class<?>[] groups() default {};
  Class<? extends Payload>[] payload() default {};
}

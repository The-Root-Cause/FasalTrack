package com.therootcause.fasaltrack.server.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;


/**
 * Custom validation annotation to enforce role-specific rules.
 * (e.g., Consumers cannot have Aadhaar/District/State).
 */

@Documented
@Constraint(validatedBy = UserRoleValidator.class)
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidUserRole {
    String message() default "Invalid user details based on role";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}

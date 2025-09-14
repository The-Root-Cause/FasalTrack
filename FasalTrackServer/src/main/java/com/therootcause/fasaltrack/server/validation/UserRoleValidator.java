package com.therootcause.fasaltrack.server.validation;

import com.therootcause.fasaltrack.server.entity.User;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;


/**
 * Validator implementation for @ValidUserRole.
 * Enforces role-based rules for User entity.
 */

public class UserRoleValidator implements ConstraintValidator<ValidUserRole, User> {

    @Override
    public boolean isValid(User user, ConstraintValidatorContext context) {
        if (user == null || user.getRole() == null) return true;

        boolean valid = true;

        switch (user.getRole()) {
            case CONSUMER, COMPANY  -> {
                // Aadhaar, District, State must be null
                if (user.getAadhaarNo() != null || user.getDistrict() != null || user.getState() != null) {
                    context.disableDefaultConstraintViolation();
                    context.buildConstraintViolationWithTemplate("Consumer cannot have Aadhaar, District, or State")
                            .addConstraintViolation();
                    valid = false;
                }
            }
            case FARMER-> {
                // Aadhaar, District, State must NOT be null
                if (user.getAadhaarNo() == null || user.getDistrict() == null || user.getState() == null) {
                    context.disableDefaultConstraintViolation();
                    context.buildConstraintViolationWithTemplate("Farmer/Company must provide Aadhaar, District, and State")
                            .addConstraintViolation();
                    valid = false;
                }
            }
        }

        return valid;
    }
}

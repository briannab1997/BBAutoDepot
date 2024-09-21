package com.example.demo.validators;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import com.example.demo.domain.Part;

public class ValidDeletePartValidator implements ConstraintValidator<ValidDeletePart, Part> {

    @Override
    public void initialize(ValidDeletePart constraintAnnotation) {
    }

    @Override
    public boolean isValid(Part part, ConstraintValidatorContext context) {
        if (part == null) {
            return false;
        }

        return true;
    }
}

package com.example.demo.validators;

import com.example.demo.domain.Product;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class EnufPartsValidator implements ConstraintValidator<EnufParts, Product> {

    @Override
    public void initialize(EnufParts constraintAnnotation) {
    }

    @Override
    public boolean isValid(Product product, ConstraintValidatorContext context) {
        if (product == null) {
            return false;
        }
        return product.getPrice() > 0;
    }
}

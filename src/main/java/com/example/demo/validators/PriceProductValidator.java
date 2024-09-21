package com.example.demo.validators;

import com.example.demo.domain.Product;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PriceProductValidator implements ConstraintValidator<PriceProduct, Product> {

    @Override
    public void initialize(PriceProduct constraintAnnotation) {
    }

    @Override
    public boolean isValid(Product product, ConstraintValidatorContext context) {
        if (product == null) {
            return false;
        }

        return product.getPrice() > 0;
    }
}

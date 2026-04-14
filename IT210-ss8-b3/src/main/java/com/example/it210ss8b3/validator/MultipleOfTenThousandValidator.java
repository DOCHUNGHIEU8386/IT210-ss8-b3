package com.example.it210ss8b3.validator;

import com.example.it210ss8b3.annotation.MultipleOfTenThousand;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class MultipleOfTenThousandValidator
        implements ConstraintValidator<MultipleOfTenThousand, Long> {

    private static final long MIN = 50000;
    private static final long STEP = 10000;

    @Override
    public boolean isValid(Long value, ConstraintValidatorContext context) {

        if (value == null) {
            return true; // để @NotNull xử lý
        }

        if (value < MIN) return false;

        return value % STEP == 0;
    }
}
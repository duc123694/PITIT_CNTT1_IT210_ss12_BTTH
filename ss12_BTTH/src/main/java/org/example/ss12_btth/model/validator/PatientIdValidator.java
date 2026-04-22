package org.example.ss12_btth.model.validator;


import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PatientIdValidator implements ConstraintValidator<PatientIdFormat, String> {
    @Override
    public void initialize(PatientIdFormat constraintAnnotation) {
    }

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        return value != null && value.startsWith("BN-");
    }
}

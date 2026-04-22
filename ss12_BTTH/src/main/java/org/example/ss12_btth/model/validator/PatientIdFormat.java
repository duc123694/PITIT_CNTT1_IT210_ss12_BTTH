package org.example.ss12_btth.model.validator;

import jakarta.validation.Constraint;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Constraint(validatedBy = PatientIdValidator.class)
@Target({ ElementType.FIELD })
@Retention(RetentionPolicy.RUNTIME)
public @interface PatientIdFormat {
    String message() default "Mã bệnh nhân phải bắt đầu bằng 'BN-'";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}

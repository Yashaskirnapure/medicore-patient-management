package com.management.patient_service.exception;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;

public class EmailAlreadyExistsException extends RuntimeException {

    public EmailAlreadyExistsException(@NotEmpty(message = "Email is required") @Email(message = "Provide valid email") String s) { super(s); }
}

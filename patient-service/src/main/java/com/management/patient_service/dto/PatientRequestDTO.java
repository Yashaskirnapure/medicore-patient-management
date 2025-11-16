package com.management.patient_service.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDate;

@Data
public class PatientRequestDTO {
    @NotEmpty(message = "Name should not be blank")
    @Size(max = 100, message = "Name cannot exceed 100 letters")
    private String name;

    @NotEmpty(message = "Email is required")
    @Email(message = "Provide valid email")
    private String email;

    @NotNull(message = "Age is required")
    @Positive(message = "Age should be positive")
    private Integer age;

    @NotNull(message = "Date of Birth is required")
    private LocalDate dateOfBirth;
}

package com.management.patient_service.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Data
@Builder
public class PatientResponseDTO {
    private String id;
    private String name;
    private Integer age;
    private String email;
    private LocalDate dateOfBirth;
}

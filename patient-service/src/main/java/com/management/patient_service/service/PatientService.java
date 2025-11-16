package com.management.patient_service.service;

import com.management.patient_service.dto.PatientRequestDTO;
import com.management.patient_service.dto.PatientResponseDTO;
import com.management.patient_service.exception.EmailAlreadyExistsException;
import com.management.patient_service.exception.PatientNotFoundException;
import com.management.patient_service.model.Patient;
import com.management.patient_service.repository.PatientRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class PatientService {
    private final PatientRepository patientRepository;
    public PatientService(PatientRepository patientRepository){
        this.patientRepository = patientRepository;
    }

    public List<PatientResponseDTO> getAllPatients() {
        List<Patient> patientsList = patientRepository.findAll();

        return patientsList.stream()
                .map(patient -> PatientResponseDTO.builder()
                        .id(patient.getId().toString())
                        .name(patient.getName())
                        .age(patient.getAge())
                        .email(patient.getEmail())
                        .dateOfBirth(patient.getDateOfBirth())
                        .build()
                )
                .toList();
    }

    public PatientResponseDTO createPatient(PatientRequestDTO patientRequest){
        if(patientRepository.existsByEmail(patientRequest.getEmail())){
            throw new EmailAlreadyExistsException("This email already exists."+patientRequest.getEmail());
        }

        Patient patient = Patient.builder()
                .name(patientRequest.getName())
                .email(patientRequest.getEmail())
                .age(patientRequest.getAge())
                .dateOfBirth(patientRequest.getDateOfBirth())
                .build();

        patientRepository.save(patient);

        return PatientResponseDTO.builder()
                .id(patient.getId().toString())
                .name(patient.getName())
                .age(patient.getAge())
                .email(patient.getEmail())
                .dateOfBirth(patient.getDateOfBirth())
                .build();
    }

    public PatientResponseDTO updatePatient(UUID id, PatientRequestDTO patientRequestDTO){
        Patient patient = patientRepository.findById(id).orElseThrow(() -> new PatientNotFoundException("Patient not found with ID: "+id));

        if(patientRepository.existsByEmailAndIdNot(patientRequestDTO.getEmail(), id)){
            throw new EmailAlreadyExistsException("A patient with this email " + "already exists" + patientRequestDTO.getEmail());
        }

        patient.setName(patientRequestDTO.getName());
        patient.setAge(patientRequestDTO.getAge());
        patient.setEmail(patientRequestDTO.getEmail());
        patient.setDateOfBirth(patientRequestDTO.getDateOfBirth());

        patientRepository.save(patient);

        return PatientResponseDTO.builder()
                .id(patient.getId().toString())
                .name(patient.getName())
                .age(patient.getAge())
                .email(patient.getEmail())
                .dateOfBirth(patient.getDateOfBirth())
                .build();
    }

    public void deletePatient(UUID id){
        patientRepository.deleteById(id);
    }
}

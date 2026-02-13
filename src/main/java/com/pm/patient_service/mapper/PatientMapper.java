package com.pm.patient_service.mapper;

import java.time.LocalDate;

import com.pm.patient_service.dto.PatientRequestDTO;
import com.pm.patient_service.dto.PatientResponseDTO;
import com.pm.patient_service.model.Patient;

public class PatientMapper {
    public static PatientResponseDTO toDTO(Patient patient) {
        PatientResponseDTO patientDTO = new PatientResponseDTO();
        patientDTO.setId(patient.getId().toString());
        patientDTO.setName(patient.getName().toString());
        patientDTO.setEmail(patient.getEmail().toString());
        patientDTO.setAddress(patient.getAddress().toString());
        patientDTO.setDateOfBirth(patient.getDateOfBirth().toString());

        return patientDTO;
    }

    public static Patient toModel(PatientRequestDTO patientReq) {
        Patient patient = new Patient();
        patient.setName(patientReq.getName());
        patient.setEmail(patientReq.getEmail());
        patient.setAddress(patientReq.getAddress());
        patient.setDateOfBirth(LocalDate.parse(patientReq.getDateOfBirth()));
        patient.setregisteredDate(LocalDate.parse(patientReq.getRegisteredDate()));
        
        return patient;
    }
    
}

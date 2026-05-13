package com.mukesh.patientservice.service;

import com.mukesh.patientservice.dto.PatientResponseDTO;
import com.mukesh.patientservice.mapper.PatientMapper;
import com.mukesh.patientservice.model.Patient;
import com.mukesh.patientservice.repository.PatientRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientService {
    private final PatientRepository patientRepository;

    public PatientService(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    public List<PatientResponseDTO> getPatients() {
        List<Patient> patients = patientRepository.findAll();

        return patients.stream().map(PatientMapper::toDTO).toList();
    }
}

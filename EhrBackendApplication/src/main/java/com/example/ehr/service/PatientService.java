package com.example.ehr.service;

import com.example.ehr.model.Patient;
import com.example.ehr.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientRepository patientRepository;
    
    public PatientService(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    public Patient create(Patient patient) {
        return patientRepository.save(patient);
    }

    public Patient get(Long id) {
        return patientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient not found"));
    }

    public List<Patient> getAll() {
        return patientRepository.findAll();
    }

    public Patient update(Long id, Patient updated) {
        Patient patient = get(id);

        patient.setName(updated.getName());
        patient.setEmail(updated.getEmail());
        patient.setPhone(updated.getPhone());
        patient.setDob(updated.getDob());

        return patientRepository.save(patient);
    }


    public void delete(Long id) {
        patientRepository.deleteById(id);
    }
}

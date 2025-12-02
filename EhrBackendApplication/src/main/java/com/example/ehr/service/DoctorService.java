package com.example.ehr.service;

import com.example.ehr.model.Doctor;
import com.example.ehr.repository.DoctorRepository;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DoctorService {

    private final DoctorRepository doctorRepository;

  
    public DoctorService(DoctorRepository doctorRepository) {
        this.doctorRepository = doctorRepository;
    }
    public Doctor create(Doctor doctor) {
        return doctorRepository.save(doctor);
    }

    public Doctor get(Long id) {
        return doctorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));
    }

    public List<Doctor> getAll() {
        return doctorRepository.findAll();
    }

    public Doctor update(Long id, Doctor updated) {
        Doctor doctor = get(id);

        doctor.setName(updated.getName());
        doctor.setSpecialization(updated.getSpecialization());
        doctor.setExperience(updated.getExperience()); // <-- use "experience" instead of "experienceYears"

        return doctorRepository.save(doctor);
    }


    public void delete(Long id) {
        doctorRepository.deleteById(id);
    }
}

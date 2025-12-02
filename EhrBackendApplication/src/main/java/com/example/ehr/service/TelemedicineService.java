package com.example.ehr.service;

import com.example.ehr.model.Doctor;
import com.example.ehr.model.Patient;
import com.example.ehr.model.TelemedicineSession;
import com.example.ehr.repository.DoctorRepository;
import com.example.ehr.repository.PatientRepository;
import com.example.ehr.repository.TelemedicineRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TelemedicineService {

    private final TelemedicineRepository telemedicineRepository;
    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;

    public TelemedicineService(TelemedicineRepository telemedicineRepository,
            DoctorRepository doctorRepository,
            PatientRepository patientRepository) {
			this.telemedicineRepository = telemedicineRepository;
			this.doctorRepository = doctorRepository;
			this.patientRepository = patientRepository;
}
    // Start a new session using doctorId and patientId
    public TelemedicineSession startSession(Long doctorId, Long patientId) {
        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        TelemedicineSession session = new TelemedicineSession();
        session.setDoctor(doctor);
        session.setPatient(patient);
        session.setStartTime(LocalDateTime.now());
        session.setActive(true);

        return telemedicineRepository.save(session);
    }

    // End session
    public void endSession(Long sessionId) {
        TelemedicineSession session = telemedicineRepository.findById(sessionId)
                .orElseThrow(() -> new RuntimeException("Session not found"));
        if (!session.isActive()) throw new RuntimeException("Session already ended");

        session.setActive(false);
        session.setEndTime(LocalDateTime.now());
        telemedicineRepository.save(session);
    }

    // Get session history for a user (doctor/patient)
    public List<TelemedicineSession> getHistory(Long userId) {
        return telemedicineRepository.findByDoctorIdOrPatientId(userId, userId);
    }
}

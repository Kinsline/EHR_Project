package com.example.ehr.service;

import com.example.ehr.model.Appointment;
import com.example.ehr.repository.AppointmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    
   
    public AppointmentService(AppointmentRepository appointmentRepository) {
        this.appointmentRepository = appointmentRepository;
    }

    public Appointment create(Appointment appointment) {
        return appointmentRepository.save(appointment);
    }

    public Appointment get(Long id) {
        return appointmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Appointment not found"));
    }

    public List<Appointment> getAll() {
        return appointmentRepository.findAll();
    }

    public Appointment update(Long id, Appointment updated) {
        Appointment appointment = get(id);

        appointment.setDate(updated.getDate());
        appointment.setTime(updated.getTime());
        appointment.setDoctor(updated.getDoctor());
        appointment.setPatient(updated.getPatient());
        appointment.setStatus(updated.getStatus());

        return appointmentRepository.save(appointment);
    }

    public void delete(Long id) {
        appointmentRepository.deleteById(id);
    }
}

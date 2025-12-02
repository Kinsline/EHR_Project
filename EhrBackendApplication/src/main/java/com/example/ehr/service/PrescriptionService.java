package com.example.ehr.service;

import com.example.ehr.model.Prescription;
import com.example.ehr.repository.PrescriptionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PrescriptionService {

    private final PrescriptionRepository prescriptionRepository;
    
    public PrescriptionService(PrescriptionRepository prescriptionRepository) {
        this.prescriptionRepository = prescriptionRepository;
    }

    public Prescription create(Prescription prescription) {
        return prescriptionRepository.save(prescription);
    }

    public Prescription get(Long id) {
        return prescriptionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Prescription not found"));
    }

    public List<Prescription> getAll() {
        return prescriptionRepository.findAll();
    }

    public Prescription update(Long id, Prescription updated) {
        Prescription prescription = get(id);

        prescription.setMedication(updated.getMedication()); // Capital M
        prescription.setDosage(updated.getDosage());
        prescription.setInstructions(updated.getInstructions());

        return prescriptionRepository.save(prescription);
    }


    public void delete(Long id) {
        prescriptionRepository.deleteById(id);
    }
}

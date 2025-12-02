package com.example.ehr.controller;

import com.example.ehr.model.Prescription;
import com.example.ehr.service.PrescriptionService;
import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/prescriptions")
@RequiredArgsConstructor
public class PrescriptionController {

    private final PrescriptionService prescriptionService;
    
    @Autowired
    public PrescriptionController(PrescriptionService prescriptionService) {
        this.prescriptionService = prescriptionService; // initialize final field
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody Prescription prescription) {
        return ResponseEntity.ok(prescriptionService.create(prescription));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> get(@PathVariable Long id) {
        return ResponseEntity.ok(prescriptionService.get(id));
    }

    @GetMapping
    public ResponseEntity<?> all() {
        return ResponseEntity.ok(prescriptionService.getAll());
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(
            @PathVariable Long id,
            @RequestBody Prescription update) {
        return ResponseEntity.ok(prescriptionService.update(id, update));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        prescriptionService.delete(id);
        return ResponseEntity.ok("Prescription deleted");
    }
}

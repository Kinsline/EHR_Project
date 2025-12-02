package com.example.ehr.controller;

import com.example.ehr.model.TelemedicineSession;
import com.example.ehr.service.TelemedicineService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/telemedicine")
@RequiredArgsConstructor
public class TelemedicineController {

    private final TelemedicineService telemedicineService;
    
    public TelemedicineController(TelemedicineService telemedicineService) {
        this.telemedicineService = telemedicineService;
    }


    @PostMapping("/start")
    public ResponseEntity<TelemedicineSession> startSession(
            @RequestParam Long doctorId,
            @RequestParam Long patientId) {

        TelemedicineSession session = telemedicineService.startSession(doctorId, patientId);
        return ResponseEntity.ok(session);
    }

    @PostMapping("/end")
    public ResponseEntity<String> endSession(@RequestParam Long sessionId) {
        telemedicineService.endSession(sessionId);
        return ResponseEntity.ok("Session ended successfully");
    }

    @GetMapping("/history")
    public ResponseEntity<List<TelemedicineSession>> getHistory(@RequestParam Long userId) {
        List<TelemedicineSession> history = telemedicineService.getHistory(userId);
        return ResponseEntity.ok(history);
    }
}

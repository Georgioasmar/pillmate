package com.pillmate.backend.controller;

import com.pillmate.backend.model.Medication;
import com.pillmate.backend.repo.MedicationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/medications")
public class MedicationController {

    @Autowired
    private MedicationRepository medicationRepository;

    @GetMapping
    public List<Medication> getAllMedications() {
        return medicationRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Medication> getMedicationById(@PathVariable Long id) {
        return medicationRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Medication createMedication(@RequestBody Medication medication) {
        return medicationRepository.save(medication);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Medication> updateMedication(
            @PathVariable Long id,
            @RequestBody Medication medicationDetails
    ) {
        return medicationRepository.findById(id)
                .map(med -> {
                    med.setName(medicationDetails.getName());
                    med.setDosage(medicationDetails.getDosage());
                    med.setForm(medicationDetails.getForm());
                    med.setDescription(medicationDetails.getDescription());
                    med.setImagePath(medicationDetails.getImagePath());
                    med.setStockQty(medicationDetails.getStockQty());
                    med.setMinQty(medicationDetails.getMinQty());
                    Medication updated = medicationRepository.save(med);
                    return ResponseEntity.ok(updated);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMedication(@PathVariable Long id) {
        return medicationRepository.findById(id)
                .map(med -> {
                    medicationRepository.delete(med);
                    return ResponseEntity.noContent().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}

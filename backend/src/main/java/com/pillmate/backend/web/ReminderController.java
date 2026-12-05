package com.pillmate.backend.web;

import com.pillmate.backend.model.Reminder;
import com.pillmate.backend.repo.PrescriptionRepository;   // ← import
import com.pillmate.backend.repo.ReminderRepository;
import com.pillmate.backend.service.ReminderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.DeleteMapping;


import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/reminders")
public class ReminderController {
    private final ReminderService        service;
    private final PrescriptionRepository prescriptions;     // ← field

    public ReminderController(ReminderService service,
                              PrescriptionRepository prescriptions) {
        this.service       = service;
        this.prescriptions = prescriptions;                 // ← init
    }

    @GetMapping
    public List<ReminderDto> list() {
        return service.getAll().stream()
                .map(r -> {
                    // look up the prescription name; fall back if missing
                    String name = prescriptions.findById(r.getPrescriptionId())
                            .map(p -> p.getName())
                            .orElse("(unknown)");
                    return new ReminderDto(
                            r.getId(),
                            name,
                            r.getDateTime(),
                            r.isTaken()
                    );
                })
                .collect(Collectors.toList());
    }

    @PutMapping("/{id}/taken")
    public ResponseEntity<Void> markTaken(@PathVariable Long id) {
        service.markAsTaken(id);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }


}

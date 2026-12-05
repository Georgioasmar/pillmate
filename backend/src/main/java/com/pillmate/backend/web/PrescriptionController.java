package com.pillmate.backend.web;

import com.pillmate.backend.model.Prescription;
import com.pillmate.backend.repo.PrescriptionRepository;
import com.pillmate.backend.service.ReminderService;  // ← added this import
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/prescriptions")
public class PrescriptionController {
    private final PrescriptionRepository repo;
    private final ReminderService       reminderService;  // ← added this field

    // ← updated constructor to receive ReminderService
    public PrescriptionController(PrescriptionRepository repo,
                                  ReminderService reminderService) {
        this.repo            = repo;
        this.reminderService = reminderService;
    }

    @GetMapping
    public List<Prescription> all() {
        return repo.findAll();
    }

    @PostMapping
    public Prescription create(@RequestBody Prescription p) {
        Prescription saved = repo.save(p);
        // ← regenerate reminders immediately
        reminderService.regenerateForPrescription(saved);
        return saved;
    }

    @PutMapping("/{id}")
    public Prescription update(@PathVariable Long id,
                               @RequestBody Prescription p) {
        p.setId(id);
        Prescription updated = repo.save(p);
        // ← regenerate reminders on update
        reminderService.regenerateForPrescription(updated);
        return updated;
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repo.deleteById(id);
    }
}

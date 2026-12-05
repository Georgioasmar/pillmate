package com.pillmate.backend.service;

import com.pillmate.backend.model.Prescription;
import com.pillmate.backend.model.Reminder;
import com.pillmate.backend.repo.ReminderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;  // ← added this import

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ReminderService {
    private final ReminderRepository repo;

    public ReminderService(ReminderRepository repo) {
        this.repo = repo;
    }

    // ← add this so your controller’s GET /api/reminders works
    public List<Reminder> getAll() {
        return repo.findAll();
    }

    // ← add this so your controller’s PUT /taken works
    @Transactional
    public void markAsTaken(Long id) {
        Reminder r = repo.findById(id).orElseThrow();
        r.setTaken(true);
        repo.save(r);
    }

    /** Clear & rebuild all reminders for a given prescription */
    @Transactional
    public void regenerateForPrescription(Prescription p) {
        // 1) delete old ones
        repo.deleteByPrescriptionId(p.getId());

        LocalDate start = p.getStartDate() != null
                ? p.getStartDate()
                : LocalDate.now();
        int duration = p.getDurationInDays() != null
                ? p.getDurationInDays()
                : 0;

        for (int offset = 0; offset < duration; offset++) {
            LocalDate day = start.plusDays(offset);

            if (p.getReminderTimes() != null && !p.getReminderTimes().isEmpty()) {
                for (var time : p.getReminderTimes()) {
                    LocalDateTime dt = day.atTime(time);
                    repo.save(new Reminder(p.getId(), dt));
                }
            }
            // (If you later support more complex recurrence, add WEEKLY/MONTHLY here)
        }
    }

    @Transactional
    public void deleteById(Long id) {
        repo.deleteById(id);
    }

}

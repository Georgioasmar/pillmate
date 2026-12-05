package com.pillmate.backend.repo;

import com.pillmate.backend.model.Reminder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;   // ← added this import

public interface ReminderRepository extends JpaRepository<Reminder,Long> {
    // delete by prescriptionId needs @Transactional
    @Transactional
    void deleteByPrescriptionId(Long prescriptionId);

}

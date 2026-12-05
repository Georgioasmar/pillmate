package com.pillmate.backend.repo;

import com.pillmate.backend.model.Medication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MedicationRepository extends JpaRepository<Medication, Long> {
    // (we can add custom query methods here later if needed)
}

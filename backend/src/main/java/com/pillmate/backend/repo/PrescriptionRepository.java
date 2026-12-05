package com.pillmate.backend.repo;

import com.pillmate.backend.model.Prescription;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PrescriptionRepository extends JpaRepository<Prescription, Long> { }

package com.pillmate.data;

import java.util.List;
import com.pillmate.Medication;
import com.pillmate.Prescription;

public interface DataManager {
    // Medication CRUD
    List<Medication> getAllMedications();
    void addMedication(Medication m);
    void updateMedication(Medication m);
    void removeMedication(Medication m);

    // Prescription CRUD
    List<Prescription> getAllPrescriptions();
    void addPrescription(Prescription p);
    void updatePrescription(Prescription p);
    void removePrescription(Prescription p);
}

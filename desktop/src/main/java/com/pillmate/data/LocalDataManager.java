package com.pillmate.data;

import com.pillmate.Medication;
import com.pillmate.Prescription;

import java.util.List;
import java.util.ArrayList;

public class LocalDataManager implements DataManager {
    private final List<Medication> medications   = new ArrayList<>();
    private final List<Prescription> prescriptions = new ArrayList<>();

    public LocalDataManager() {
        loadAll();
    }

    /** Load both lists from disk (e.g. JSON files). */
    public void loadAll() {
        // TODO: read medications.json → medications list
        // TODO: read prescriptions.json → prescriptions list
    }

    @Override
    public List<Medication> getAllMedications() {
        return medications;
    }

    @Override
    public void addMedication(Medication m) {
        medications.add(m);
        saveMedications();
    }

    @Override
    public void updateMedication(Medication m) {
        // in‐place object mutated; just re‐save
        saveMedications();
    }

    @Override
    public void removeMedication(Medication m) {
        medications.remove(m);
        saveMedications();
    }

    @Override
    public List<Prescription> getAllPrescriptions() {
        return prescriptions;
    }

    @Override
    public void addPrescription(Prescription p) {
        prescriptions.add(p);
        savePrescriptions();
    }

    @Override
    public void updatePrescription(Prescription p) {
        savePrescriptions();
    }

    @Override
    public void removePrescription(Prescription p) {
        prescriptions.remove(p);
        savePrescriptions();
    }

    // Persist to disk

    private void saveMedications() {
        // TODO: serialize `medications` list to medications.json
    }

    private void savePrescriptions() {
        // TODO: serialize `prescriptions` list to prescriptions.json
    }
}

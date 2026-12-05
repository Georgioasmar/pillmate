package com.pillmate;

import java.util.ArrayList;
import java.util.List;

public class PrescriptionsRepository {

    private static final List<Prescription> prescriptions = new ArrayList<>();

    public static void add(Prescription prescription) {
        prescriptions.add(prescription);
    }

    public static List<Prescription> getAll() {
        return new ArrayList<>(prescriptions); // return a copy to avoid direct modification
    }

    public static void clear() {
        prescriptions.clear();
    }
}

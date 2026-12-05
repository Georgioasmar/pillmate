package com.pillmate.data;

public class DataManagerFactory {
    private static DataManager instance;

    /**
     * Returns the singleton DataManager.
     * By default, uses LocalDataManager (in‐memory + JSON).
     */
    public static DataManager get() {
        if (instance == null) {
            instance = new LocalDataManager();
        }
        return instance;
    }

    /**
     * Switch over to a cloud‐based DataManager (once implemented).
     * Right now calling this will throw; implement CloudDataManager when ready.
     */
    public static void useCloud() {
        throw new UnsupportedOperationException("CloudDataManager not implemented yet");
    }
}

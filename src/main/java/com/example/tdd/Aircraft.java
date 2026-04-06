package com.example.tdd;

public class Aircraft {
    private final int fuelLevel;
    private final boolean doorsClosed;
    private final boolean weatherSuitable;

    public Aircraft(int fuelLevel, boolean doorsClosed, boolean weatherSuitable) {
        this.fuelLevel = fuelLevel;
        this.doorsClosed = doorsClosed;
        this.weatherSuitable = weatherSuitable;
    }

    public boolean takeOff() {
        // KOD ADIMI: minimum davranisi sagla, sartlar tutmuyorsa kalkisa izin verme.
        if (!canTakeOff()) {
            return false;
        }
        return true;
    }

    // REFACTOR ADIMI: kurallari tek bir yerde toplayarak okunabilirligi artir.
    private boolean canTakeOff() {
        return fuelLevel >= 50 && doorsClosed && weatherSuitable;
    }
}

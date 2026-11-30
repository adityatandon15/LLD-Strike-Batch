package parkinglot.vehicle;

import parkinglot.parking.SpotType;

import java.util.Locale;
import java.util.Objects;

public abstract class Vehicle {
    private final String registrationNumber;

    protected Vehicle(String registrationNumber) {
        String normalized = Objects.requireNonNull(registrationNumber)
                .strip().toUpperCase(Locale.ROOT);
        if (normalized.isEmpty()) {
            throw new IllegalArgumentException("Registration number is required");
        }
        this.registrationNumber = normalized;
    }

    public String getRegistrationNumber() { return registrationNumber; }
    public abstract VehicleType getType();
    public abstract SpotType getRequiredSpotType();
}

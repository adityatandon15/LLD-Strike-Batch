package parkinglot.parking;

import parkinglot.vehicle.Vehicle;

import java.util.Objects;

public class ParkingSpot {
    private final String spotId;
    private final SpotType spotType;
    private Vehicle parkedVehicle;

    public ParkingSpot(String spotId, SpotType spotType) {
        this.spotId = Objects.requireNonNull(spotId);
        this.spotType = Objects.requireNonNull(spotType);
        if (spotId.isBlank()) throw new IllegalArgumentException("Spot ID is required");
    }

    public String getSpotId() { return spotId; }
    public SpotType getSpotType() { return spotType; }
    public Vehicle getParkedVehicle() { return parkedVehicle; }

    public boolean isAvailable() {
        return parkedVehicle == null;
    }

    public boolean canFitVehicle(Vehicle vehicle) {
        return spotType == vehicle.getRequiredSpotType();
    }

    // Inventory mutations are coordinated by ParkingLot.
    void parkVehicle(Vehicle vehicle) {
        Objects.requireNonNull(vehicle);
        if (!isAvailable()) throw new IllegalStateException("Spot is already occupied");
        if (!canFitVehicle(vehicle)) throw new IllegalArgumentException("Incompatible spot");
        parkedVehicle = vehicle;
    }

    void removeVehicle() {
        if (isAvailable()) throw new IllegalStateException("Spot is already empty");
        parkedVehicle = null;
    }
}

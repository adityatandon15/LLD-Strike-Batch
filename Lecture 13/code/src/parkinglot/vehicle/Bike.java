package parkinglot.vehicle;

import parkinglot.parking.SpotType;

public class Bike extends Vehicle {
    public Bike(String registrationNumber) {
        super(registrationNumber);
    }

    @Override
    public VehicleType getType() { return VehicleType.BIKE; }

    @Override
    public SpotType getRequiredSpotType() { return SpotType.SMALL; }
}

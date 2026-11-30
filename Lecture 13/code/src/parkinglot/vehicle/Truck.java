package parkinglot.vehicle;

import parkinglot.parking.SpotType;

public class Truck extends Vehicle {
    public Truck(String registrationNumber) {
        super(registrationNumber);
    }

    @Override
    public VehicleType getType() { return VehicleType.TRUCK; }

    @Override
    public SpotType getRequiredSpotType() { return SpotType.LARGE; }
}

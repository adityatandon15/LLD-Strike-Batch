package parkinglot.vehicle;

import parkinglot.parking.SpotType;

public class Car extends Vehicle {
    public Car(String registrationNumber) {
        super(registrationNumber);
    }

    @Override
    public VehicleType getType() { return VehicleType.CAR; }

    @Override
    public SpotType getRequiredSpotType() { return SpotType.MEDIUM; }
}

package parkinglot.factory;

import parkinglot.vehicle.Bike;
import parkinglot.vehicle.Car;
import parkinglot.vehicle.Truck;
import parkinglot.vehicle.Vehicle;
import parkinglot.vehicle.VehicleType;

import java.util.Objects;

public final class VehicleFactory {
    private VehicleFactory() {}

    public static Vehicle createVehicle(VehicleType type, String registrationNumber) {
        return switch (Objects.requireNonNull(type)) {
            case BIKE -> new Bike(registrationNumber);
            case CAR -> new Car(registrationNumber);
            case TRUCK -> new Truck(registrationNumber);
        };
    }
}

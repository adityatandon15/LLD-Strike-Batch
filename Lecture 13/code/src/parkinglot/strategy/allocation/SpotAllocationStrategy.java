package parkinglot.strategy.allocation;

import parkinglot.parking.ParkingFloor;
import parkinglot.parking.ParkingSpot;
import parkinglot.vehicle.Vehicle;

import java.util.List;
import java.util.Optional;

public interface SpotAllocationStrategy {
    // Select only; do not mutate the parking inventory.
    Optional<ParkingSpot> findSpot(Vehicle vehicle, List<ParkingFloor> floors);
}

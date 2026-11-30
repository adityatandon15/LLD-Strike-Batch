package parkinglot.strategy.allocation;

import parkinglot.parking.ParkingFloor;
import parkinglot.parking.ParkingSpot;
import parkinglot.vehicle.Vehicle;

import java.util.List;
import java.util.Optional;

public class FirstAvailableStrategy implements SpotAllocationStrategy {
    @Override
    public Optional<ParkingSpot> findSpot(Vehicle vehicle, List<ParkingFloor> floors) {
        for (ParkingFloor floor : floors) {
            for (ParkingSpot spot : floor.getSpots()) {
                if (spot.isAvailable() && spot.canFitVehicle(vehicle)) {
                    return Optional.of(spot);
                }
            }
        }
        return Optional.empty();
    }
}

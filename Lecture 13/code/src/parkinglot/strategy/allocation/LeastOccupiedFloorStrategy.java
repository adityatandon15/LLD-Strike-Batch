package parkinglot.strategy.allocation;

import parkinglot.parking.ParkingFloor;
import parkinglot.parking.ParkingSpot;
import parkinglot.vehicle.Vehicle;

import java.util.List;
import java.util.Optional;

public class LeastOccupiedFloorStrategy implements SpotAllocationStrategy {
    @Override
    public Optional<ParkingSpot> findSpot(Vehicle vehicle, List<ParkingFloor> floors) {
        ParkingSpot bestSpot = null;
        double lowestOccupancy = Double.POSITIVE_INFINITY;
        // Floors are supplied in ascending order; ties favor the lower floor.
        for (ParkingFloor floor : floors) {
            ParkingSpot candidate = null;
            for (ParkingSpot spot : floor.getSpots()) {
                if (spot.isAvailable() && spot.canFitVehicle(vehicle)) {
                    candidate = spot;
                    break;
                }
            }
            if (candidate == null) continue;
            double occupancy = floor.getOccupancyPercentage();
            if (occupancy < lowestOccupancy) {
                lowestOccupancy = occupancy;
                bestSpot = candidate;
            }
        }
        return Optional.ofNullable(bestSpot);
    }
}

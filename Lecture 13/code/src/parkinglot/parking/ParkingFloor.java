package parkinglot.parking;

import java.util.List;

public class ParkingFloor {
    private final int floorNumber;
    private final List<ParkingSpot> spots;

    public ParkingFloor(int floorNumber, List<ParkingSpot> spots) {
        this.floorNumber = floorNumber;
        this.spots = List.copyOf(spots);
    }

    public int getFloorNumber() { return floorNumber; }
    public List<ParkingSpot> getSpots() { return spots; }

    public int getAvailableSpotCount() {
        int count = 0;
        for (ParkingSpot spot : spots) {
            if (spot.isAvailable()) count++;
        }
        return count;
    }

    public double getOccupancyPercentage() {
        if (spots.isEmpty()) return 0.0;
        return 100.0 * (spots.size() - getAvailableSpotCount()) / spots.size();
    }
}

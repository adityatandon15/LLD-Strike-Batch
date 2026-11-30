package parkinglot.gate;

import parkinglot.factory.VehicleFactory;
import parkinglot.parking.ParkingLot;
import parkinglot.parking.ParkingTicket;
import parkinglot.vehicle.Vehicle;
import parkinglot.vehicle.VehicleType;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.Optional;

public class EntryGate {
    private final String gateId;
    private final ParkingLot parkingLot;

    public EntryGate(String gateId, ParkingLot parkingLot) {
        this.gateId = Objects.requireNonNull(gateId);
        this.parkingLot = Objects.requireNonNull(parkingLot);
    }

    public String getGateId() { return gateId; }

    public Optional<ParkingTicket> processEntry(VehicleType type, String registrationNumber,
                                                 LocalDateTime entryTime) {
        Vehicle vehicle = VehicleFactory.createVehicle(type, registrationNumber);
        return parkingLot.parkVehicle(vehicle, entryTime);
    }
}

package parkinglot.parking;

import parkinglot.vehicle.Vehicle;

import java.time.LocalDateTime;
import java.util.Objects;

public class ParkingTicket {
    private final String ticketId;
    private final Vehicle vehicle;
    private final ParkingSpot parkingSpot;
    private final LocalDateTime entryTime;
    private LocalDateTime exitTime;
    private Long fee;

    ParkingTicket(String ticketId, Vehicle vehicle, ParkingSpot parkingSpot,
                  LocalDateTime entryTime) {
        this.ticketId = Objects.requireNonNull(ticketId);
        this.vehicle = Objects.requireNonNull(vehicle);
        this.parkingSpot = Objects.requireNonNull(parkingSpot);
        this.entryTime = Objects.requireNonNull(entryTime);
    }

    public String getTicketId() { return ticketId; }
    public Vehicle getVehicle() { return vehicle; }
    public ParkingSpot getParkingSpot() { return parkingSpot; }
    public LocalDateTime getEntryTime() { return entryTime; }
    public LocalDateTime getExitTime() { return exitTime; }
    public Long getFee() { return fee; }

    public TicketStatus getStatus() {
        return exitTime == null ? TicketStatus.ACTIVE : TicketStatus.CLOSED;
    }

    public void validateExitTime(LocalDateTime time) {
        if (Objects.requireNonNull(time).isBefore(entryTime)) {
            throw new IllegalArgumentException("Exit time cannot be before entry time");
        }
    }

    void close(LocalDateTime exitTime, long fee) {
        if (getStatus() == TicketStatus.CLOSED) {
            throw new IllegalStateException("Ticket is already closed");
        }
        validateExitTime(exitTime);
        if (fee < 0) throw new IllegalArgumentException("Fee cannot be negative");
        this.fee = fee;
        this.exitTime = exitTime;
    }
}

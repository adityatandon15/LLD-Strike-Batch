package parkinglot.parking;

import parkinglot.strategy.allocation.SpotAllocationStrategy;
import parkinglot.vehicle.Vehicle;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;

// Single-threaded teaching example; all gates share this inventory.
public final class ParkingLot {
    private static final ParkingLot INSTANCE = new ParkingLot();

    private List<ParkingFloor> floors = List.of();
    private SpotAllocationStrategy allocationStrategy;
    private boolean initialized;
    private long nextTicketId = 1;
    private final Map<String, ParkingTicket> tickets = new HashMap<>();
    private final Map<String, String> activeTicketsByVehicle = new HashMap<>();

    private ParkingLot() {}

    public static ParkingLot getInstance() { return INSTANCE; }

    public void initialize(List<ParkingFloor> floors, SpotAllocationStrategy strategy) {
        if (initialized) throw new IllegalStateException("Parking lot is already initialized");
        Objects.requireNonNull(strategy);
        List<ParkingFloor> orderedFloors = new ArrayList<>(List.copyOf(floors));
        orderedFloors.sort(Comparator.comparingInt(ParkingFloor::getFloorNumber));
        Set<Integer> floorNumbers = new HashSet<>();
        Set<String> spotIds = new HashSet<>();
        for (ParkingFloor floor : orderedFloors) {
            if (!floorNumbers.add(floor.getFloorNumber())) {
                throw new IllegalArgumentException("Duplicate floor number");
            }
            for (ParkingSpot spot : floor.getSpots()) {
                if (!spotIds.add(spot.getSpotId())) {
                    throw new IllegalArgumentException("Duplicate spot ID: " + spot.getSpotId());
                }
                if (!spot.isAvailable()) {
                    throw new IllegalArgumentException("Initial spots must be empty");
                }
            }
        }
        this.floors = List.copyOf(orderedFloors);
        this.allocationStrategy = strategy;
        this.initialized = true;
    }

    public List<ParkingFloor> getFloors() {
        ensureInitialized();
        return floors;
    }

    public void setAllocationStrategy(SpotAllocationStrategy strategy) {
        ensureInitialized();
        allocationStrategy = Objects.requireNonNull(strategy);
    }

    public Optional<ParkingTicket> parkVehicle(Vehicle vehicle, LocalDateTime entryTime) {
        ensureInitialized();
        Objects.requireNonNull(vehicle);
        Objects.requireNonNull(entryTime);
        String registration = vehicle.getRegistrationNumber();
        if (activeTicketsByVehicle.containsKey(registration)) {
            throw new IllegalStateException("Vehicle already has an active ticket: " + registration);
        }

        Optional<ParkingSpot> selected = allocationStrategy.findSpot(vehicle, floors);
        if (selected.isEmpty()) return Optional.empty();

        ParkingSpot spot = selected.get();
        String ticketId = String.format("T%03d", nextTicketId);
        ParkingTicket ticket = new ParkingTicket(ticketId, vehicle, spot, entryTime);

        spot.parkVehicle(vehicle);
        tickets.put(ticketId, ticket);
        activeTicketsByVehicle.put(registration, ticketId);
        nextTicketId++;
        return Optional.of(ticket);
    }

    public ParkingTicket getActiveTicket(String ticketId) {
        ensureInitialized();
        ParkingTicket ticket = tickets.get(ticketId);
        if (ticket == null) throw new IllegalArgumentException("Unknown ticket: " + ticketId);
        if (ticket.getStatus() != TicketStatus.ACTIVE) {
            throw new IllegalStateException("Ticket is already closed: " + ticketId);
        }
        return ticket;
    }

    // Public for cross-package access; called by ExitGate after simulated payment succeeds.
    public void completeCheckout(String ticketId, LocalDateTime exitTime, long fee) {
        ParkingTicket ticket = getActiveTicket(ticketId);
        ParkingSpot spot = ticket.getParkingSpot();
        if (spot.getParkedVehicle() != ticket.getVehicle()) {
            throw new IllegalStateException("Ticket does not match parking spot occupancy");
        }
        ticket.close(exitTime, fee);
        spot.removeVehicle();
        activeTicketsByVehicle.remove(ticket.getVehicle().getRegistrationNumber());
    }

    private void ensureInitialized() {
        if (!initialized) throw new IllegalStateException("Initialize parking lot first");
    }
}

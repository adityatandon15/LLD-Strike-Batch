package parkinglot;

import parkinglot.gate.EntryGate;
import parkinglot.gate.ExitGate;
import parkinglot.parking.ParkingFloor;
import parkinglot.parking.ParkingLot;
import parkinglot.parking.ParkingSpot;
import parkinglot.parking.ParkingTicket;
import parkinglot.parking.SpotType;
import parkinglot.parking.TicketStatus;
import parkinglot.strategy.allocation.FirstAvailableStrategy;
import parkinglot.strategy.allocation.LeastOccupiedFloorStrategy;
import parkinglot.strategy.pricing.FlatRatePricingStrategy;
import parkinglot.strategy.pricing.HourlyPricingStrategy;
import parkinglot.strategy.pricing.PricingStrategy;
import parkinglot.vehicle.VehicleType;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public class Main {
    public static void main(String[] args) {
        ParkingLot parkingLot = ParkingLot.getInstance();
        parkingLot.initialize(List.of(createFloor(1), createFloor(2), createFloor(3)),
                new FirstAvailableStrategy());

        EntryGate entry1 = new EntryGate("ENTRY-1", parkingLot);
        EntryGate entry2 = new EntryGate("ENTRY-2", parkingLot);
        PricingStrategy hourly = new HourlyPricingStrategy();
        ExitGate exit1 = new ExitGate("EXIT-1", parkingLot, hourly);
        ExitGate exit2 = new ExitGate("EXIT-2", parkingLot, hourly);
        LocalDateTime start = LocalDateTime.of(2026, 11, 27, 10, 0);

        System.out.println("=== 1. First available allocation ===");
        ParkingTicket car1 = enter(entry1, VehicleType.CAR, "DL01AB1234", start);
        ParkingTicket bike1 = enter(entry2, VehicleType.BIKE, "DL02CD5678", start);
        ParkingTicket car2 = enter(entry2, VehicleType.CAR, "DL03EF9012", start);
        ParkingTicket car3 = enter(entry1, VehicleType.CAR, "DL04GH3456", start);
        check(car1.getParkingSpot().getSpotId().equals("F1-M01"), "First available floor 1");
        check(car3.getParkingSpot().getSpotId().equals("F2-M01"), "Spill to floor 2");

        System.out.println("\n=== 2. Duplicate registration rejected ===");
        try {
            entry2.processEntry(VehicleType.CAR, "dl01ab1234", start);
            throw new AssertionError("Duplicate entry accepted");
        } catch (IllegalStateException e) { System.out.println(e.getMessage()); }

        System.out.println("\n=== 3. Hourly checkout at a different gate ===");
        long fee = exit2.checkout(car1.getTicketId(), start.plusHours(2).plusMinutes(20), true);
        System.out.println(exit2.getGateId() + ": " + car1.getTicketId() + " paid Rs. " + fee
                + "; status=" + car1.getStatus() + "; spot=" + car1.getParkingSpot().getSpotId() + " released");
        check(fee == 120 && car1.getStatus() == TicketStatus.CLOSED && car1.getParkingSpot().isAvailable(), "Hourly checkout");

        System.out.println("\n=== 4. Failed payment and ticket reuse ===");
        try {
            exit1.checkout(bike1.getTicketId(), start.plusMinutes(30), false);
            throw new AssertionError("Failed payment accepted");
        } catch (IllegalStateException e) { System.out.println(e.getMessage()); }
        check(bike1.getStatus() == TicketStatus.ACTIVE && !bike1.getParkingSpot().isAvailable(), "Payment failure retains state");
        System.out.println(bike1.getTicketId() + " remains " + bike1.getStatus());
        try {
            exit1.checkout(car1.getTicketId(), start.plusHours(3), true);
            throw new AssertionError("Closed ticket reused");
        } catch (IllegalStateException e) { System.out.println(e.getMessage()); }

        System.out.println("\n=== 5. Reuse the released spot ===");
        ParkingTicket returning = enter(entry1, VehicleType.CAR, "DL01AB1234", start.plusHours(3));
        check(returning.getParkingSpot() == car1.getParkingSpot() && !returning.getTicketId().equals(car1.getTicketId()), "Reentry with new ticket");

        System.out.println("\n=== 6. Switch to least occupied floor ===");
        parkingLot.setAllocationStrategy(new LeastOccupiedFloorStrategy());
        ParkingTicket truck = enter(entry2, VehicleType.TRUCK, "DL05JK7890", start.plusHours(3));
        check(truck.getParkingSpot().getSpotId().equals("F3-L01"), "Least occupied floor");

        System.out.println("\n=== 7. Switch both exit gates to flat-rate pricing ===");
        PricingStrategy flat = new FlatRatePricingStrategy();
        exit1.setPricingStrategy(flat);
        exit2.setPricingStrategy(flat);
        long flatFee = exit1.checkout(truck.getTicketId(), start.plusHours(8), true);
        System.out.println(exit1.getGateId() + ": " + truck.getTicketId() + " paid Rs. " + flatFee);
        check(flatFee == 150, "Flat rate pricing");

        System.out.println("\n=== 8. Fill all remaining car spots ===");
        parkingLot.setAllocationStrategy(new FirstAvailableStrategy());
        enter(entry1, VehicleType.CAR, "DL06AA0001", start.plusHours(8));
        enter(entry2, VehicleType.CAR, "DL06AA0002", start.plusHours(8));
        enter(entry1, VehicleType.CAR, "DL06AA0003", start.plusHours(8));
        Optional<ParkingTicket> rejected = entry2.processEntry(VehicleType.CAR, "DL06AA0004", start.plusHours(8));
        check(rejected.isEmpty(), "No compatible spot available");
        System.out.println("ENTRY-2: No compatible spot available for DL06AA0004");

        System.out.println("\n=== Final availability ===");
        for (ParkingFloor floor : parkingLot.getFloors()) {
            System.out.printf("Floor %d: %d/%d spots available%n", floor.getFloorNumber(),
                    floor.getAvailableSpotCount(), floor.getSpots().size());
        }
        System.out.println("All demonstration checks passed.");
    }

    private static ParkingFloor createFloor(int number) {
        String prefix = "F" + number + "-";
        return new ParkingFloor(number, List.of(
                new ParkingSpot(prefix + "S01", SpotType.SMALL),
                new ParkingSpot(prefix + "S02", SpotType.SMALL),
                new ParkingSpot(prefix + "M01", SpotType.MEDIUM),
                new ParkingSpot(prefix + "M02", SpotType.MEDIUM),
                new ParkingSpot(prefix + "L01", SpotType.LARGE)
        ));
    }

    private static ParkingTicket enter(EntryGate gate, VehicleType type, String registration,
                                       LocalDateTime time) {
        ParkingTicket ticket = gate.processEntry(type, registration, time).orElseThrow();
        System.out.println(gate.getGateId() + ": " + type + " " + registration + " -> "
                + ticket.getParkingSpot().getSpotId() + " [" + ticket.getTicketId() + "]");
        return ticket;
    }

    private static void check(boolean condition, String description) {
        if (!condition) throw new AssertionError(description);
    }
}

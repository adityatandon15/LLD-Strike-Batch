package parkinglot.strategy.pricing;

import parkinglot.parking.ParkingTicket;
import parkinglot.vehicle.VehicleType;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Map;

public class HourlyPricingStrategy implements PricingStrategy {
    private final Map<VehicleType, Long> hourlyRates = Map.of(
            VehicleType.BIKE, 20L,
            VehicleType.CAR, 40L,
            VehicleType.TRUCK, 60L
    );

    @Override
    public long calculateFee(ParkingTicket ticket, LocalDateTime exitTime) {
        ticket.validateExitTime(exitTime);
        Duration duration = Duration.between(ticket.getEntryTime(), exitTime);
        long hours = duration.toHours();
        if (!duration.minusHours(hours).isZero()) hours++;
        long billableHours = Math.max(1, hours);
        return Math.multiplyExact(billableHours, hourlyRates.get(ticket.getVehicle().getType()));
    }
}

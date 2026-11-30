package parkinglot.strategy.pricing;

import parkinglot.parking.ParkingTicket;
import parkinglot.vehicle.VehicleType;

import java.time.LocalDateTime;
import java.util.Map;

public class FlatRatePricingStrategy implements PricingStrategy {
    private final Map<VehicleType, Long> flatRates = Map.of(
            VehicleType.BIKE, 50L,
            VehicleType.CAR, 100L,
            VehicleType.TRUCK, 150L
    );

    @Override
    public long calculateFee(ParkingTicket ticket, LocalDateTime exitTime) {
        ticket.validateExitTime(exitTime);
        return flatRates.get(ticket.getVehicle().getType());
    }
}

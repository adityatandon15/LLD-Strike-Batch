package parkinglot.strategy.pricing;

import parkinglot.parking.ParkingTicket;

import java.time.LocalDateTime;

public interface PricingStrategy {
    long calculateFee(ParkingTicket ticket, LocalDateTime exitTime);
}

package parkinglot.gate;

import parkinglot.parking.ParkingLot;
import parkinglot.parking.ParkingTicket;
import parkinglot.strategy.pricing.PricingStrategy;

import java.time.LocalDateTime;
import java.util.Objects;

public class ExitGate {
    private final String gateId;
    private final ParkingLot parkingLot;
    private PricingStrategy pricingStrategy;

    public ExitGate(String gateId, ParkingLot parkingLot, PricingStrategy pricingStrategy) {
        this.gateId = Objects.requireNonNull(gateId);
        this.parkingLot = Objects.requireNonNull(parkingLot);
        this.pricingStrategy = Objects.requireNonNull(pricingStrategy);
    }

    public String getGateId() { return gateId; }

    public long checkout(String ticketId, LocalDateTime exitTime, boolean paymentSuccessful) {
        ParkingTicket ticket = parkingLot.getActiveTicket(ticketId);
        ticket.validateExitTime(exitTime);
        long fee = pricingStrategy.calculateFee(ticket, exitTime);
        if (fee < 0) throw new IllegalStateException("Pricing strategy returned a negative fee");
        if (!paymentSuccessful) {
            throw new IllegalStateException("Payment failed. Checkout cancelled.");
        }
        parkingLot.completeCheckout(ticketId, exitTime, fee);
        return fee;
    }

    public void setPricingStrategy(PricingStrategy pricingStrategy) {
        this.pricingStrategy = Objects.requireNonNull(pricingStrategy);
    }
}

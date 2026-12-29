package il.ac.braude.parking.server.domain.strategy;

import il.ac.braude.parking.common.ParkingSpotDTO;

import java.time.LocalTime;

/**
 * Pricing policy: base rate 5.0 ILS/hr (EV +3.0 ILS/hr), peak hours 08:00-12:00 apply 1.5x multiplier.
 */
public class PeakHoursPricingStrategy implements PricingStrategy {

    private static final double BASE_RATE = 5.0;
    private static final double EV_SURCHARGE = 3.0;
    private static final double PEAK_MULTIPLIER = 1.5;

    private static final LocalTime PEAK_START = LocalTime.of(8, 0);
    private static final LocalTime PEAK_END = LocalTime.of(12, 0);

    @Override
    public double calculateHourlyRate(ParkingSpotDTO spot, LocalTime requestTime) {
        // Same EV definition as EvChargingStrategy: zone ZONE_EV or spotId starting with "EV-".
        boolean evSpot = "ZONE_EV".equalsIgnoreCase(spot.zoneName()) || spot.spotId().startsWith("EV-");
        double rate = BASE_RATE + (evSpot ? EV_SURCHARGE : 0.0);

        // Peak window is [08:00, 12:00): 08:00 is included, 12:00 is not.
        boolean peak = !requestTime.isBefore(PEAK_START) && requestTime.isBefore(PEAK_END);
        return peak ? rate * PEAK_MULTIPLIER : rate;
    }
}

package il.ac.braude.parking.server.domain.state;

import il.ac.braude.parking.common.ParkingSpotDTO;

import java.util.Objects;

/**
 * State representing a RESERVED parking spot.
 */
public class ReservedState implements ParkingSpotState {

    @Override
    public String name() {
        return "RESERVED";
    }

    @Override
    public boolean canReserve() {
        return false;
    }

    @Override
    public ParkingSpotDTO reserve(ParkingSpotDTO current, String studentId) {
        throw new IllegalStateException("Spot " + current.spotId() + " is already RESERVED by " + current.reservedBy());
    }

    @Override
    public ParkingSpotDTO release(ParkingSpotDTO current, String studentId) {
        if (!Objects.equals(studentId, current.reservedBy())) {
            throw new IllegalStateException("Spot " + current.spotId() + " is not reserved by " + studentId);
        }
        return new ParkingSpotDTO(current.spotId(), current.zoneName(), "AVAILABLE", null, current.version() + 1);
    }

    @Override
    public ParkingSpotDTO markMaintenance(ParkingSpotDTO current) {
        throw new IllegalStateException("Cannot place a RESERVED spot (" + current.spotId() + ") into MAINTENANCE");
    }

    @Override
    public ParkingSpotDTO restoreAvailable(ParkingSpotDTO current) {
        throw new IllegalStateException("Reserved spot " + current.spotId() + " must be released by its owner");
    }
}

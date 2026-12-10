package com.coldchain.storage.platform.u202419311.storage.domain.model.aggregates;

import com.coldchain.storage.platform.u202419311.shared.domain.model.valueobjects.StorageCapacity;
import com.coldchain.storage.platform.u202419311.storage.domain.model.valueobjects.RoomStatus;

/**
 * Cold room with an exclusive reception point.
 * @author Matthew Shinko Okuhama Diaz
 */
public class ColdRoom {
    private final Long id;
    private final String roomCode;
    private final String locationCode;
    private StorageCapacity availableCapacity;
    private Long activeBookingId;

    public ColdRoom(Long id, String roomCode, String locationCode, StorageCapacity capacity, Long activeBookingId) {
        if (roomCode == null || !roomCode.matches("CC-[0-9]{6}") || locationCode == null || locationCode.isBlank() || capacity == null) {
            throw new IllegalArgumentException("invalid");
        }
        this.id = id;
        this.roomCode = roomCode;
        this.locationCode = locationCode;
        this.availableCapacity = capacity;
        this.activeBookingId = activeBookingId;
    }

    public Long getId() {
        return id;
    }

    public String getRoomCode() {
        return roomCode;
    }

    public String getLocationCode() {
        return locationCode;
    }

    public StorageCapacity getAvailableCapacity() {
        return availableCapacity;
    }

    public Long getActiveBookingId() {
        return activeBookingId;
    }

    public RoomStatus getRoomStatus() {
        return activeBookingId == null && availableCapacity.amount().signum() > 0 ? RoomStatus.AVAILABLE : RoomStatus.UNAVAILABLE;
    }

    public boolean isEligibleForBooking() {
        return getRoomStatus() == RoomStatus.AVAILABLE;
    }

    public void validateBooking(StorageCapacity requested) {
        if (!isEligibleForBooking()) throw new IllegalStateException("unavailable");
        availableCapacity.subtract(requested);
    }

    /** Commits capacity and assigns the room's exclusive reception point. */
    public void reserve(Long bookingId, StorageCapacity requested) {
        if (bookingId == null || bookingId <= 0) throw new IllegalArgumentException("invalid");
        if (bookingId.equals(activeBookingId)) return;
        validateBooking(requested);
        availableCapacity = availableCapacity.subtract(requested);
        activeBookingId = bookingId;
    }
}

// Implementa la disponibilidad y asignación de cámaras

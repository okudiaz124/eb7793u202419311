package com.coldchain.storage.platform.u202419311.storage.domain.model.aggregates;

import com.coldchain.storage.platform.u202419311.shared.domain.model.valueobjects.StorageCapacity;
import com.coldchain.storage.platform.u202419311.storage.domain.model.valueobjects.BookingStatus;

import java.time.LocalDateTime;
import java.time.ZoneId;

/**
 * Storage booking with a customer, room and requested capacity.
 * @author Matthew Shinko Okuhama Diaz
 */
public record StorageBooking(Long id, Long roomId, String customerCode, StorageCapacity requestedCapacity,
                             BookingStatus bookingStatus, LocalDateTime requestedAt) {
    public StorageBooking {
        if (roomId == null || roomId <= 0 || customerCode == null || !customerCode.matches("[A-Z]{3}[0-9]{3}")
                || requestedCapacity == null || requestedCapacity.amount().signum() <= 0 || bookingStatus == null
                || requestedAt == null || requestedAt.isAfter(LocalDateTime.now(ZoneId.of("America/Lima")))) {
            throw new IllegalArgumentException("invalid");
        }
    }
}

// Valida los datos de la reserva

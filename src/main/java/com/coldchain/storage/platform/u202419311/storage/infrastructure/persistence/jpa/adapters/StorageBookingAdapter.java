package com.coldchain.storage.platform.u202419311.storage.infrastructure.persistence.jpa.adapters;

import org.springframework.stereotype.Repository;
import lombok.RequiredArgsConstructor;
import com.coldchain.storage.platform.u202419311.storage.domain.model.aggregates.StorageBooking;
import com.coldchain.storage.platform.u202419311.storage.domain.repositories.StorageBookingRepository;
import com.coldchain.storage.platform.u202419311.storage.infrastructure.persistence.jpa.entities.StorageBookingEntity;
import com.coldchain.storage.platform.u202419311.storage.infrastructure.persistence.jpa.repositories.StorageBookingJpaRepository;

/**
 * Persists the pending booking and returns its generated ID.
 * @author Matthew Shinko Okuhama Diaz
 */
@Repository
@RequiredArgsConstructor
public class StorageBookingAdapter implements StorageBookingRepository {
    private final StorageBookingJpaRepository bookings;

    public StorageBooking save(StorageBooking booking) {
        var row = new StorageBookingEntity();
        row.setRoomId(booking.roomId());
        row.setCustomerCode(booking.customerCode());
        row.setAmount(booking.requestedCapacity().amount());
        row.setUnit(booking.requestedCapacity().unit());
        row.setRequestedAt(booking.requestedAt());
        row.setBookingStatus(booking.bookingStatus());
        bookings.saveAndFlush(row);
        return new StorageBooking(row.getId(), row.getRoomId(), row.getCustomerCode(), booking.requestedCapacity(),
                row.getBookingStatus(), row.getRequestedAt());
    }
}

// Persiste la reserva y obtiene su identificador

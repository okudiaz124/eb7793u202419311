package com.coldchain.storage.platform.u202419311.storage.application.internal.eventhandlers;

import com.coldchain.storage.platform.u202419311.storage.domain.model.events.StorageBookingCreatedEvent;
import com.coldchain.storage.platform.u202419311.storage.domain.repositories.ColdRoomRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

/**
 * Assigns the reception point once per booking event.
 * @author Matthew Shinko Okuhama Diaz
 */
@Component
@RequiredArgsConstructor
public class StorageBookingCreatedEventHandler {
    private final ColdRoomRepository rooms;

    @EventListener
    @Transactional(propagation = Propagation.MANDATORY)
    public void handle(StorageBookingCreatedEvent event) {
        var room = rooms.findById(event.roomId()).orElseThrow(() -> new IllegalStateException("missing"));
        if (event.bookingId().equals(room.getActiveBookingId())) return;
        room.reserve(event.bookingId(), event.requestedCapacity());
        rooms.update(room);
    }
}

// Procesa el evento y descuenta la capacidad una sola vez

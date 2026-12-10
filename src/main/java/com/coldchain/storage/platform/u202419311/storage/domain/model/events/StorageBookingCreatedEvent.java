package com.coldchain.storage.platform.u202419311.storage.domain.model.events;

import java.time.LocalDateTime;
import com.coldchain.storage.platform.u202419311.shared.domain.model.valueobjects.StorageCapacity;

/**
 * Signals that a pending booking has received its identifier.
 * @author Matthew Shinko Okuhama Diaz
 */
public record StorageBookingCreatedEvent(Long roomId, Long bookingId, StorageCapacity requestedCapacity, LocalDateTime requestedAt) {}

// Define el evento de reserva creada

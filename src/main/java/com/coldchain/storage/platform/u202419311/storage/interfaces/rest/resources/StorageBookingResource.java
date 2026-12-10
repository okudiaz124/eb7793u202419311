package com.coldchain.storage.platform.u202419311.storage.interfaces.rest.resources;

import com.coldchain.storage.platform.u202419311.storage.domain.model.valueobjects.BookingStatus;

/**
 * Public representation of a registered booking.
 * @author Matthew Shinko Okuhama Diaz
 */
public record StorageBookingResource(Long id, Long roomId, String customerCode, CapacityResource requestedCapacity,
                                     BookingStatus bookingStatus, String requestedAt) {}

// Define la respuesta de registro

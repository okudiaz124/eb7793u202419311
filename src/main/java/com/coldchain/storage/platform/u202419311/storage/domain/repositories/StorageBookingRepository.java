package com.coldchain.storage.platform.u202419311.storage.domain.repositories;

import com.coldchain.storage.platform.u202419311.storage.domain.model.aggregates.StorageBooking;

/**
 * Persistence port for new bookings.
 * @author Matthew Shinko Okuhama Diaz
 */
public interface StorageBookingRepository { StorageBooking save(StorageBooking booking); }

// Define el repositorio de reservas

package com.coldchain.storage.platform.u202419311.storage.domain.model.commands;

import java.time.LocalDateTime;
import com.coldchain.storage.platform.u202419311.shared.domain.model.valueobjects.StorageCapacity;

/**
 * Carries the data for a new booking.
 * @author Matthew Shinko Okuhama Diaz
 */
public record CreateStorageBookingCommand(Long roomId, String customerCode, StorageCapacity requestedCapacity, LocalDateTime requestedAt) {}

// Define el comando de registro

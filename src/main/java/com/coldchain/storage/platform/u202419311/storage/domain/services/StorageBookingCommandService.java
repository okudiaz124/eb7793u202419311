package com.coldchain.storage.platform.u202419311.storage.domain.services;

import com.coldchain.storage.platform.u202419311.shared.application.result.Result;
import com.coldchain.storage.platform.u202419311.storage.domain.model.aggregates.StorageBooking;
import com.coldchain.storage.platform.u202419311.storage.domain.model.commands.CreateStorageBookingCommand;

/**
 * Registers storage bookings.
 * @author Matthew Shinko Okuhama Diaz
 */
public interface StorageBookingCommandService { Result<StorageBooking, String> handle(CreateStorageBookingCommand command); }

// Define el servicio de registro

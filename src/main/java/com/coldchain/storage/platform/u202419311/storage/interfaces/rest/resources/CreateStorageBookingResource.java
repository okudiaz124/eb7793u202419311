package com.coldchain.storage.platform.u202419311.storage.interfaces.rest.resources;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Request body for registering a storage booking.
 * @author Matthew Shinko Okuhama Diaz
 */
public record CreateStorageBookingResource(Long roomId, String customerCode, CapacityResource requestedCapacity,
        @Schema(example = "2026-12-01 08:30:00") String requestedAt) {}

// Define los datos de entrada de la reserva

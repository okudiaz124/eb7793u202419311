package com.coldchain.storage.platform.u202419311.storage.interfaces.rest.resources;

import com.coldchain.storage.platform.u202419311.storage.domain.model.valueobjects.RoomStatus;

/**
 * Public representation of a cold room and its derived status.
 * @author Matthew Shinko Okuhama Diaz
 */
public record ColdRoomResource(Long id, String roomCode, String locationCode, CapacityResource availableCapacity,
                               Long activeBookingId, RoomStatus roomStatus) {}

// Define la respuesta de cámara

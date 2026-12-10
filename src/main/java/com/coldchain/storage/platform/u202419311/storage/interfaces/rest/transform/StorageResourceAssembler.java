package com.coldchain.storage.platform.u202419311.storage.interfaces.rest.transform;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;
import java.time.format.DateTimeParseException;
import com.coldchain.storage.platform.u202419311.storage.interfaces.rest.resources.*;
import com.coldchain.storage.platform.u202419311.storage.domain.model.aggregates.*;
import com.coldchain.storage.platform.u202419311.storage.domain.model.commands.CreateStorageBookingCommand;
import com.coldchain.storage.platform.u202419311.shared.domain.model.valueobjects.StorageCapacity;

/**
 * Maps REST resources, domain objects and commands.
 * @author Matthew Shinko Okuhama Diaz
 */
public final class StorageResourceAssembler {
    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("uuuu-MM-dd HH:mm:ss")
            .withResolverStyle(ResolverStyle.STRICT);

    private StorageResourceAssembler() {}

    public static CreateStorageBookingCommand toCommand(CreateStorageBookingResource body) {
        if (body == null || body.requestedCapacity() == null || body.requestedAt() == null)
            throw new IllegalArgumentException("invalid");
        try {
            var capacity = new StorageCapacity(body.requestedCapacity().amount(), body.requestedCapacity().unit());
            return new CreateStorageBookingCommand(body.roomId(), body.customerCode(), capacity,
                    LocalDateTime.parse(body.requestedAt(), FORMAT));
        } catch (DateTimeParseException ex) {
            throw new IllegalArgumentException("invalid", ex);
        }
    }

    private static CapacityResource capacity(StorageCapacity value) {
        return new CapacityResource(value.amount(), value.unit());
    }

    public static ColdRoomResource toResource(ColdRoom room) {
        return new ColdRoomResource(room.getId(), room.getRoomCode(), room.getLocationCode(),
                capacity(room.getAvailableCapacity()), room.getActiveBookingId(), room.getRoomStatus());
    }

    public static StorageBookingResource toResource(StorageBooking booking) {
        return new StorageBookingResource(booking.id(), booking.roomId(), booking.customerCode(),
                capacity(booking.requestedCapacity()), booking.bookingStatus(), FORMAT.format(booking.requestedAt()));
    }
}

// Convierte comandos y respuestas de almacenamiento

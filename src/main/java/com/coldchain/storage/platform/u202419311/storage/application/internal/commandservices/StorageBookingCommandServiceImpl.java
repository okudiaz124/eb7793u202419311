package com.coldchain.storage.platform.u202419311.storage.application.internal.commandservices;

import com.coldchain.storage.platform.u202419311.shared.application.result.Result;
import com.coldchain.storage.platform.u202419311.storage.domain.model.aggregates.StorageBooking;
import com.coldchain.storage.platform.u202419311.storage.domain.model.commands.CreateStorageBookingCommand;
import com.coldchain.storage.platform.u202419311.storage.domain.model.events.StorageBookingCreatedEvent;
import com.coldchain.storage.platform.u202419311.storage.domain.model.valueobjects.BookingStatus;
import com.coldchain.storage.platform.u202419311.storage.domain.repositories.ColdRoomRepository;
import com.coldchain.storage.platform.u202419311.storage.domain.repositories.StorageBookingRepository;
import com.coldchain.storage.platform.u202419311.storage.domain.services.StorageBookingCommandService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.interceptor.TransactionAspectSupport;

/**
 * Coordinates validation, insertion and synchronous capacity assignment.
 * @author Matthew Shinko Okuhama Diaz
 */
@Service
@RequiredArgsConstructor
public class StorageBookingCommandServiceImpl implements StorageBookingCommandService {
    private final ColdRoomRepository rooms;
    private final StorageBookingRepository bookings;
    private final ApplicationEventPublisher events;

    /**
     * Creates a booking and publishes its event before committing the transaction.
     * @param command requested booking
     * @return committed booking or business failure
     */
    @Transactional
    public Result<StorageBooking, String> handle(CreateStorageBookingCommand command) {
        try {
            var pending = new StorageBooking(null, command.roomId(), command.customerCode(),
                    command.requestedCapacity(), BookingStatus.PENDING, command.requestedAt());
            var room = rooms.findById(command.roomId());
            if (room.isEmpty()) return Result.failure("missing");
            room.get().validateBooking(command.requestedCapacity());
            var saved = bookings.save(pending);
            events.publishEvent(new StorageBookingCreatedEvent(saved.roomId(), saved.id(), saved.requestedCapacity(), saved.requestedAt()));
            return Result.success(saved);
        } catch (IllegalArgumentException | IllegalStateException ex) {
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            return Result.failure(ex.getMessage());
        }
    }
}

// Registra la reserva y publica el evento en una transacción

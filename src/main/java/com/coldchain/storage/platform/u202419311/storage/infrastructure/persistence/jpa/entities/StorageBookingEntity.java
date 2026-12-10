package com.coldchain.storage.platform.u202419311.storage.infrastructure.persistence.jpa.entities;

import com.coldchain.storage.platform.u202419311.shared.domain.model.valueobjects.CapacityUnit;
import com.coldchain.storage.platform.u202419311.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import com.coldchain.storage.platform.u202419311.storage.domain.model.valueobjects.BookingStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

/**
 * StorageBooking persistence state and audit metadata.
 * @author Matthew Shinko Okuhama Diaz
 */
@Getter
@Setter
@Entity(name = "StorageBooking")
@Table(name = "StorageBooking")
public class StorageBookingEntity extends AuditableAbstractPersistenceEntity {
    @Column(nullable = false)
    private Long roomId;
    @Column(nullable = false)
    private String customerCode;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BookingStatus bookingStatus;
    @Column(nullable = false)
    private LocalDateTime requestedAt;
    @Column(precision = 15, scale = 2, nullable = false)
    private java.math.BigDecimal amount;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CapacityUnit unit;
}

// Mapea la persistencia de StorageBooking

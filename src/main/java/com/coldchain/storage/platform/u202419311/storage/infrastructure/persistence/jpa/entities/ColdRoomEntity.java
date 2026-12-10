package com.coldchain.storage.platform.u202419311.storage.infrastructure.persistence.jpa.entities;

import com.coldchain.storage.platform.u202419311.shared.domain.model.valueobjects.CapacityUnit;
import com.coldchain.storage.platform.u202419311.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

/**
 * ColdRoom persistence state and audit metadata.
 * @author Matthew Shinko Okuhama Diaz
 */
@Getter
@Setter
@Entity(name = "ColdRoom")
@Table(name = "ColdRoom")
public class ColdRoomEntity extends AuditableAbstractPersistenceEntity {
    @Column(nullable = false, unique = true)
    private String roomCode;
    @Column(nullable = false)
    private String locationCode;
    private Long activeBookingId;
    @Version
    private Long version;
    @Column(precision = 15, scale = 2, nullable = false)
    private java.math.BigDecimal amount;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CapacityUnit unit;
}

// Mapea la persistencia de ColdRoom

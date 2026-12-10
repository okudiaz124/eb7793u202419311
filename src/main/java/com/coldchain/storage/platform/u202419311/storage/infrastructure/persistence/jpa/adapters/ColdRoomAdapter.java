package com.coldchain.storage.platform.u202419311.storage.infrastructure.persistence.jpa.adapters;

import com.coldchain.storage.platform.u202419311.shared.domain.model.valueobjects.StorageCapacity;
import com.coldchain.storage.platform.u202419311.storage.domain.model.aggregates.ColdRoom;
import com.coldchain.storage.platform.u202419311.storage.domain.repositories.ColdRoomRepository;
import com.coldchain.storage.platform.u202419311.storage.infrastructure.persistence.jpa.entities.ColdRoomEntity;
import com.coldchain.storage.platform.u202419311.storage.infrastructure.persistence.jpa.repositories.ColdRoomJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Maps cold rooms to managed, versioned persistence entities.
 * @author Matthew Shinko Okuhama Diaz
 */
@Repository
@RequiredArgsConstructor
public class ColdRoomAdapter implements ColdRoomRepository {
    private final ColdRoomJpaRepository rooms;

    public List<ColdRoom> findAll() {
        return rooms.findAll(org.springframework.data.domain.Sort.by("id")).stream().map(this::toDomain).toList();
    }

    public Optional<ColdRoom> findById(Long id) {
        return rooms.findById(id).map(this::toDomain);
    }

    private ColdRoom toDomain(ColdRoomEntity row) {
        return new ColdRoom(row.getId(), row.getRoomCode(), row.getLocationCode(),
                new StorageCapacity(row.getAmount(), row.getUnit()), row.getActiveBookingId());
    }

    /** Updates the same managed entity loaded in the booking transaction. */
    public void update(ColdRoom room) {
        var row = rooms.getReferenceById(room.getId());
        row.setAmount(room.getAvailableCapacity().amount());
        row.setActiveBookingId(room.getActiveBookingId());
        rooms.flush();
    }

    public void seedIfEmpty(List<ColdRoom> initial) {
        if (rooms.count() != 0) return;
        for (var room : initial) {
            var row = new ColdRoomEntity();
            row.setRoomCode(room.getRoomCode());
            row.setLocationCode(room.getLocationCode());
            row.setAmount(room.getAvailableCapacity().amount());
            row.setUnit(room.getAvailableCapacity().unit());
            rooms.save(row);
        }
    }
}

// Conserva la versión original al actualizar la cámara

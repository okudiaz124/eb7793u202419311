package com.coldchain.storage.platform.u202419311.storage.application.internal.eventhandlers;

import com.coldchain.storage.platform.u202419311.shared.domain.model.valueobjects.CapacityUnit;
import com.coldchain.storage.platform.u202419311.shared.domain.model.valueobjects.StorageCapacity;
import com.coldchain.storage.platform.u202419311.storage.domain.model.aggregates.ColdRoom;
import com.coldchain.storage.platform.u202419311.storage.domain.repositories.ColdRoomRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

/**
 * Seeds the four reference rooms at startup when storage is empty.
 * @author Matthew Shinko Okuhama Diaz
 */
@Component
@RequiredArgsConstructor
public class ColdRoomSeedHandler {
    private final ColdRoomRepository rooms;

    @EventListener(ApplicationReadyEvent.class)
    @Transactional
    public void seed() {
        rooms.seedIfEmpty(List.of(
                room("CC-420001", "LIM01", "12000", CapacityUnit.KG),
                room("CC-420002", "LIM02", "85.5", CapacityUnit.TON),
                room("CC-420003", "LIM03", "0", CapacityUnit.KG),
                room("CC-420004", "LIM04", "6450.75", CapacityUnit.KG)));
    }

    private ColdRoom room(String code, String location, String amount, CapacityUnit unit) {
        return new ColdRoom(null, code, location, new StorageCapacity(new BigDecimal(amount), unit), null);
    }
}

// Carga las cuatro cámaras iniciales

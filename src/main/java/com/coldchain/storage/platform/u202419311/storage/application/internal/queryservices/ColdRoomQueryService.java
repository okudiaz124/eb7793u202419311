package com.coldchain.storage.platform.u202419311.storage.application.internal.queryservices;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import com.coldchain.storage.platform.u202419311.storage.domain.model.aggregates.ColdRoom;
import com.coldchain.storage.platform.u202419311.storage.domain.repositories.ColdRoomRepository;

/**
 * Reads the current state of every cold room.
 * @author Matthew Shinko Okuhama Diaz
 */
@Service
@RequiredArgsConstructor
public class ColdRoomQueryService {
    private final ColdRoomRepository rooms;

    @Transactional(readOnly = true)
    public List<ColdRoom> findAll() {
        return rooms.findAll();
    }
}

// Implementa la consulta de cámaras

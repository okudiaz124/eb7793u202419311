package com.coldchain.storage.platform.u202419311.storage.domain.repositories;

import com.coldchain.storage.platform.u202419311.storage.domain.model.aggregates.ColdRoom;

import java.util.List;
import java.util.Optional;

/**
 * Persistence port for cold rooms.
 * @author Matthew Shinko Okuhama Diaz
 */
public interface ColdRoomRepository {
    List<ColdRoom> findAll();
    Optional<ColdRoom> findById(Long id);
    void update(ColdRoom room);
    void seedIfEmpty(List<ColdRoom> rooms);
}

// Define el repositorio de cámaras

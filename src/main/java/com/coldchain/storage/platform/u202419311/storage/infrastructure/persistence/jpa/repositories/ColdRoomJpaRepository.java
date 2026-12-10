package com.coldchain.storage.platform.u202419311.storage.infrastructure.persistence.jpa.repositories;

import com.coldchain.storage.platform.u202419311.storage.infrastructure.persistence.jpa.entities.ColdRoomEntity;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Spring Data access to ColdRoom records.
 * @author Matthew Shinko Okuhama Diaz
 */
public interface ColdRoomJpaRepository extends JpaRepository<ColdRoomEntity, Long> {}

// Agrega el acceso JPA de ColdRoom

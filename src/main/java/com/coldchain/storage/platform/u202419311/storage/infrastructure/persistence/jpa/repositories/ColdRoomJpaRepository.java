package com.coldchain.storage.platform.u202419311.storage.infrastructure.persistence.jpa.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.coldchain.storage.platform.u202419311.storage.infrastructure.persistence.jpa.entities.ColdRoomEntity;

/**
 * Spring Data access to ColdRoom records.
 * @author Matthew Shinko Okuhama Diaz
 */
public interface ColdRoomJpaRepository extends JpaRepository<ColdRoomEntity, Long> {}

// Agrega el acceso JPA de ColdRoom

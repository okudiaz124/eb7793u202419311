package com.coldchain.storage.platform.u202419311.storage.infrastructure.persistence.jpa.repositories;

import com.coldchain.storage.platform.u202419311.storage.infrastructure.persistence.jpa.entities.StorageBookingEntity;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Spring Data access to StorageBooking records.
 * @author Matthew Shinko Okuhama Diaz
 */
public interface StorageBookingJpaRepository extends JpaRepository<StorageBookingEntity, Long> {}

// Agrega el acceso JPA de StorageBooking

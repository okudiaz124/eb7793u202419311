package com.coldchain.storage.platform.u202419311.storage.infrastructure.persistence.jpa.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.coldchain.storage.platform.u202419311.storage.infrastructure.persistence.jpa.entities.StorageBookingEntity;

/**
 * Spring Data access to StorageBooking records.
 * @author Matthew Shinko Okuhama Diaz
 */
public interface StorageBookingJpaRepository extends JpaRepository<StorageBookingEntity, Long> {}

// Agrega el acceso JPA de StorageBooking

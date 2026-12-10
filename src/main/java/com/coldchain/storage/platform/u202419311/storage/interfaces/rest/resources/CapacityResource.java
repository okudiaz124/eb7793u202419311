package com.coldchain.storage.platform.u202419311.storage.interfaces.rest.resources;

import java.math.BigDecimal;
import com.coldchain.storage.platform.u202419311.shared.domain.model.valueobjects.CapacityUnit;

/**
 * Capacity expressed in the configured room unit.
 * @author Matthew Shinko Okuhama Diaz
 */
public record CapacityResource(BigDecimal amount, CapacityUnit unit) {}

// Define la representación de capacidad

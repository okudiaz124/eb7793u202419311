package com.coldchain.storage.platform.u202419311.shared.domain.model.valueobjects;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Represents a nonnegative mass with at most two significant fractional digits.
 * @author Matthew Shinko Okuhama Diaz
 */
public record StorageCapacity(BigDecimal amount, CapacityUnit unit) {
    public StorageCapacity {
        if (amount == null || unit == null || amount.signum() < 0 || amount.compareTo(new BigDecimal("9999999999999.99")) > 0) {
            throw new IllegalArgumentException("invalid");
        }
        try {
            amount = amount.setScale(2, RoundingMode.UNNECESSARY);
        } catch (ArithmeticException ex) {
            throw new IllegalArgumentException("invalid", ex);
        }
    }

    /**
     * Deducts a capacity expressed in the same unit.
     * @param other requested capacity
     * @return remaining capacity
     */
    public StorageCapacity subtract(StorageCapacity other) {
        if (other == null || unit != other.unit()) throw new IllegalArgumentException("unit");
        if (amount.compareTo(other.amount()) < 0) throw new IllegalArgumentException("insufficient");
        return new StorageCapacity(amount.subtract(other.amount()), unit);
    }
}

// Valida y descuenta la capacidad de almacenamiento

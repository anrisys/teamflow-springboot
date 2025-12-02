package com.anrisys.teamflow.auth.domain.valueobjects;

import java.util.Objects;

/**
 * Value object representing a hashed token to avoid primitive obsession
 */
public class HashedToken {
    private final String value;
    
    public HashedToken(String hashedValue) {
        if (hashedValue == null || hashedValue.trim().isEmpty()) {
            throw new IllegalArgumentException("Hashed value cannot be null or empty");
        }
        this.value = hashedValue;
    }
    
    public String getValue() {
        return value;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        HashedToken that = (HashedToken) o;
        return Objects.equals(value, that.value);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
    
    @Override
    public String toString() {
        return "HashedToken{value='[MASKED]'}"; // Masked actual hash
    }
}
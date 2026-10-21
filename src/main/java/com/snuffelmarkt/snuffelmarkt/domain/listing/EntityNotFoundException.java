package com.snuffelmarkt.snuffelmarkt.domain.listing;

import java.util.UUID;

public class EntityNotFoundException extends RuntimeException {
    public EntityNotFoundException(UUID id) {
        super("entity with id " + id + " not found");
    }
}

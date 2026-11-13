package com.snuffelmarkt.snuffelmarkt.domain.exceptions;

import java.util.UUID;

public class ListingNotFoundException extends RuntimeException {
    public ListingNotFoundException(UUID id) {
        super("Listing with id:" + id + " not found");
    }
}

package com.snuffelmarkt.snuffelmarkt.domain.listing;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public class FixedListing extends Listing {

    private final BigDecimal price;

    public FixedListing(UUID id, String title, String description, BigDecimal price,
                         ListingStatus status, Instant createdAt) {
        super(id, title, description, status, createdAt);
        if (price == null || price.signum() <= 0) {
            throw new IllegalArgumentException("price must be positive");
        }
        this.price = price;
    }

    public BigDecimal getPrice() {
        return price;
    }
}

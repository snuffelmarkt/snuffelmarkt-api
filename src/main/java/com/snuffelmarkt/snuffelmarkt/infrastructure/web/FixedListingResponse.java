package com.snuffelmarkt.snuffelmarkt.infrastructure.web;

import com.snuffelmarkt.snuffelmarkt.domain.listing.ListingStatus;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public record FixedListingResponse(
        UUID id,
        String title,
        String description,
        BigDecimal price,
        ListingStatus status,
        Instant createdAt) {
}

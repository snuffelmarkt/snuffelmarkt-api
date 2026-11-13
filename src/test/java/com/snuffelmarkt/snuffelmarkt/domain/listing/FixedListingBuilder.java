package com.snuffelmarkt.snuffelmarkt.domain.listing;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public class FixedListingBuilder {

    private UUID id = UUID.randomUUID();
    private String title = "fiets";
    private String description = "goede fiets";
    private BigDecimal price = new BigDecimal("30.00");
    private ListingStatus status = ListingStatus.ACTIVE;
    private Instant createdAt = Instant.now();

    private FixedListingBuilder() {
    }

    public static FixedListingBuilder aFixedListing() {
        return new FixedListingBuilder();
    }

    public FixedListingBuilder withId(UUID id) {
        this.id = id;
        return this;
    }

    public FixedListingBuilder withTitle(String title) {
        this.title = title;
        return this;
    }

    public FixedListingBuilder withDescription(String description) {
        this.description = description;
        return this;
    }

    public FixedListingBuilder withPrice(BigDecimal price) {
        this.price = price;
        return this;
    }

    public FixedListingBuilder withStatus(ListingStatus status) {
        this.status = status;
        return this;
    }

    public FixedListingBuilder withCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public FixedListing build() {
        return new FixedListing(id, title, description, price, status, createdAt);
    }
}

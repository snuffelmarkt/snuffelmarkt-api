package com.snuffelmarkt.snuffelmarkt.domain.listing;

import java.time.Instant;
import java.util.UUID;

public abstract class Listing {

    private final UUID id;
    private final String title;
    private final String description;
    private final ListingStatus status;
    private final Instant createdAt;

    protected Listing(UUID id, String title, String description, ListingStatus status, Instant createdAt) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("title must not be blank");
        }
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("description must not be blank");
        }
        this.id = id;
        this.title = title;
        this.description = description;
        this.status = status;
        this.createdAt = createdAt;
    }

    public UUID getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public ListingStatus getStatus() {
        return status;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}

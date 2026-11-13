package com.snuffelmarkt.snuffelmarkt.infrastructure.persistence;

import com.snuffelmarkt.snuffelmarkt.domain.listing.FixedListing;
import com.snuffelmarkt.snuffelmarkt.domain.listing.ListingStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "fixed_listing")
class FixedListingEntity {

    @Id
    private UUID id;

    @Column(nullable = false, length = 100)
    private String title;

    @Column(nullable = false, length = 1000)
    private String description;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private ListingStatus status;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    protected FixedListingEntity() {

    }

    static FixedListingEntity fromDomain(FixedListing listing) {
        FixedListingEntity entity = new FixedListingEntity();
        entity.id = listing.getId();
        entity.title = listing.getTitle();
        entity.description = listing.getDescription();
        entity.price = listing.getPrice();
        entity.status = listing.getStatus();
        entity.createdAt = listing.getCreatedAt();
        return entity;
    }

    FixedListing toDomain() {
        return new FixedListing(id, title, description, price, status, createdAt);
    }
}

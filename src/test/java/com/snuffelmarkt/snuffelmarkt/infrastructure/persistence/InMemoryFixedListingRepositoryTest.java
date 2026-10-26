package com.snuffelmarkt.snuffelmarkt.infrastructure.persistence;

import com.snuffelmarkt.snuffelmarkt.domain.listing.FixedListing;
import com.snuffelmarkt.snuffelmarkt.domain.listing.ListingStatus;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class InMemoryFixedListingRepositoryTest {
    private InMemoryFixedListingRepository repository;

    @BeforeEach
    void setUp() {
        repository = new InMemoryFixedListingRepository();
    }

    @Test
    void savesAndFindsAListingById() {
        FixedListing listing = new FixedListing(UUID.randomUUID(), "fiets", "goed fiets",
                new BigDecimal("30.00"), ListingStatus.ACTIVE, Instant.now());

        repository.saveListing(listing);

        assertThat(repository.findById(listing.getId())).contains(listing);
    }

    @Test
    void findByIdReturnsEmptyWhenNoMatch() {
        assertThat(repository.findById(UUID.randomUUID())).isEmpty();
    }

    @Test
    void throwsWhenSavingNull() {
        assertThatThrownBy(() -> repository.saveListing(null))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void findAllReturnsAllSavedListings() {
        FixedListing first = new FixedListing(UUID.randomUUID(), "fiets", "goed fiets",
                new BigDecimal("30.00"), ListingStatus.ACTIVE, Instant.now());
        FixedListing second = new FixedListing(UUID.randomUUID(), "lamp", "werkende lamp",
                new BigDecimal("10.00"), ListingStatus.ACTIVE, Instant.now());

        repository.saveListing(first);
        repository.saveListing(second);

        assertThat(repository.findAll()).contains(first, second);
    }

    @Test
    void savingAListingWithAnExistingIdReplacesIt() {
        UUID id = UUID.randomUUID();
        FixedListing original = new FixedListing(id, "fiets", "goed fiets",
                new BigDecimal("30.00"), ListingStatus.ACTIVE, Instant.now());
        FixedListing changed = new FixedListing(id, "fiets", "goed fiets",
                new BigDecimal("25.00"), ListingStatus.ACTIVE, original.getCreatedAt());

        repository.saveListing(original);
        repository.saveListing(changed);

        assertThat(repository.findById(id)).contains(changed);
        assertThat(repository.findAll()).hasSize(1);
    }

    @Test
    void updatingAListing(){
        FixedListing first = new FixedListing(UUID.randomUUID(), "fiets", "goed fiets",
                new BigDecimal("30.00"), ListingStatus.ACTIVE, Instant.now());
        FixedListing second = new FixedListing(first.getId(),"lamp", "werkende lamp",
                new BigDecimal("10.00"), ListingStatus.ACTIVE, Instant.now());
        repository.saveListing(first);
        repository.updateListing(first.getId(), second);
        assertThat(repository.findById(first.getId()).orElseThrow().getTitle()).contains("lamp");
    }
    @Test
    void deletingAListing(){
        FixedListing listing = new FixedListing(UUID.randomUUID(), "fiets", "goed fiets", new BigDecimal("30.00"), ListingStatus.ACTIVE, Instant.now());
        repository.saveListing(listing);
        repository.deleteListing(listing.getId());
        assertThat(repository.findById(listing.getId())).isEmpty();
    }
}

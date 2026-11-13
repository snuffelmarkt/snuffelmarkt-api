package com.snuffelmarkt.snuffelmarkt.infrastructure.persistence;

import com.snuffelmarkt.snuffelmarkt.domain.listing.FixedListing;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static com.snuffelmarkt.snuffelmarkt.domain.listing.FixedListingBuilder.aFixedListing;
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
        FixedListing listing = aFixedListing().build();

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
        FixedListing first = aFixedListing().build();
        FixedListing second = aFixedListing().build();

        repository.saveListing(first);
        repository.saveListing(second);

        assertThat(repository.findAll()).contains(first, second);
    }
    @Test
    void updatingAListing(){
        FixedListing first = aFixedListing().withTitle("fiets").build();
        FixedListing second = aFixedListing().withId(first.getId()).withTitle("lamp").build();
        repository.saveListing(first);
        repository.saveListing(second);
        assertThat(repository.findById(first.getId()).orElseThrow().getTitle()).contains("lamp");
        assertThat(repository.findAll()).hasSize(1);
    }
    @Test
    void deletingAListing(){
        FixedListing listing = aFixedListing().build();
        repository.saveListing(listing);
        repository.deleteListing(listing.getId());
        assertThat(repository.findById(listing.getId())).isEmpty();
    }
}

package com.snuffelmarkt.snuffelmarkt.infrastructure.persistence;

import com.snuffelmarkt.snuffelmarkt.domain.listing.FixedListing;
import com.snuffelmarkt.snuffelmarkt.domain.listing.ListingStatus;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class ListingSeederTest {
    private InMemoryFixedListingRepository repository;
    private ListingSeeder seeder;

    @BeforeEach
    void setUp() {
        repository = new InMemoryFixedListingRepository();
        seeder = new ListingSeeder(repository);
    }

    @Test
    void seedsListingsIntoTheRepository() {
        seeder.run(null);

        assertThat(repository.findAll()).isNotEmpty();
    }

    @Test
    void seededListingsAreActiveAndHaveUniqueIds() {
        seeder.run(null);

        List<FixedListing> listings = repository.findAll();
        assertThat(listings).allMatch(listing -> listing.getStatus() == ListingStatus.ACTIVE);
        assertThat(listings).extracting(FixedListing::getId).doesNotHaveDuplicates();
    }

    @Test
    void doesNotSeedAgainWhenListingsAlreadyExist() {
        seeder.run(null);
        int seededCount = repository.findAll().size();

        seeder.run(null);

        assertThat(repository.findAll()).hasSize(seededCount);
    }
}

package com.snuffelmarkt.snuffelmarkt.infrastructure.persistence;

import com.snuffelmarkt.snuffelmarkt.domain.listing.FixedListing;
import com.snuffelmarkt.snuffelmarkt.domain.listing.FixedListingBuilder;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.context.annotation.Import;

import java.time.Instant;
import java.util.UUID;

import static com.snuffelmarkt.snuffelmarkt.domain.listing.FixedListingBuilder.aFixedListing;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@DataJpaTest
@Import(JpaFixedListingRepository.class)
class JpaFixedListingRepositoryTest {

    @Autowired
    private JpaFixedListingRepository repository;

    @Autowired
    private EntityManager entityManager;

    private static FixedListingBuilder aListing() {
        return aFixedListing().withCreatedAt(Instant.parse("2026-11-01T10:00:00Z"));
    }

    private void flushAndClear() {
        entityManager.flush();
        entityManager.clear();
    }

    @Test
    void savesAndFindsAListingById() {
        FixedListing listing = aListing().build();

        repository.saveListing(listing);
        flushAndClear();

        assertThat(repository.findById(listing.getId()))
                .get()
                .usingRecursiveComparison()
                .isEqualTo(listing);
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
        FixedListing first = aListing().build();
        FixedListing second = aListing().build();

        repository.saveListing(first);
        repository.saveListing(second);
        flushAndClear();

        assertThat(repository.findAll())
                .extracting(FixedListing::getId)
                .containsExactlyInAnyOrder(first.getId(), second.getId());
    }

    @Test
    void savingWithAnExistingIdUpdatesTheListing() {
        FixedListing original = aListing().withTitle("fiets").build();
        FixedListing updated = aListing().withId(original.getId()).withTitle("lamp").build();

        repository.saveListing(original);
        flushAndClear();
        repository.saveListing(updated);
        flushAndClear();

        assertThat(repository.findById(original.getId()).orElseThrow().getTitle()).isEqualTo("lamp");
        assertThat(repository.findAll()).hasSize(1);
    }

    @Test
    void deletingAListing() {
        FixedListing listing = aListing().build();
        repository.saveListing(listing);
        flushAndClear();

        repository.deleteListing(listing.getId());
        flushAndClear();

        assertThat(repository.findById(listing.getId())).isEmpty();
    }

    @Test
    void storesADescriptionOfTheMaximumLength() {
        String longDescription = "a".repeat(1000);
        FixedListing listing = aListing().withDescription(longDescription).build();

        repository.saveListing(listing);
        flushAndClear();

        assertThat(repository.findById(listing.getId()).orElseThrow().getDescription())
                .isEqualTo(longDescription);
    }
}

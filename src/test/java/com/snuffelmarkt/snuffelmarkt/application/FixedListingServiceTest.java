package com.snuffelmarkt.snuffelmarkt.application;

import com.snuffelmarkt.snuffelmarkt.domain.exceptions.ListingNotFoundException;
import com.snuffelmarkt.snuffelmarkt.domain.listing.FixedListing;
import com.snuffelmarkt.snuffelmarkt.domain.listing.FixedListingRepository;
import com.snuffelmarkt.snuffelmarkt.domain.listing.ListingStatus;
import com.snuffelmarkt.snuffelmarkt.infrastructure.persistence.InMemoryFixedListingRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.assertj.core.api.ThrowableAssert.ThrowingCallable;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class FixedListingServiceTest {
    private FixedListingRepository listingRepository;
    private FixedListingService service;

    @BeforeEach
    void setUp() {
        listingRepository = new InMemoryFixedListingRepository();
        service = new FixedListingService(listingRepository);
    }

    @Test
    void createAFixedListing() {
        FixedListing listing = service.execute("fiets", "goed fiets", new BigDecimal("30.00"));

        assertThat(listing.getTitle()).isEqualTo("fiets");
        assertThat(listing.getDescription()).isEqualTo("goed fiets");
        assertThat(listing.getPrice()).isEqualByComparingTo("30.00");
        assertThat(listing.getStatus()).isEqualTo(ListingStatus.ACTIVE);
        assertThat(listing.getId()).isNotNull();
        assertThat(listing.getCreatedAt()).isNotNull();
        assertThat(listingRepository.findAll()).contains(listing);
    }

    @Test
    void getAFixedListingByIdTest(){
        FixedListing listing = service.execute("fiets", "fiets", new BigDecimal("30.00"));

        FixedListing fetchedFixedListing = service.getById(listing.getId());

        assertThat(listing).isEqualTo(fetchedFixedListing);
    }

    @Test
    void throwsListingNotFoundWhenFixedListingByIdDoesNotExistTest(){
        UUID unknownId = UUID.randomUUID();

        assertThatThrownBy(() -> service.getById(unknownId))
                .isInstanceOf(ListingNotFoundException.class)
                .hasMessageContaining(unknownId.toString());
    }

   @Test
   void rejectNullAsIdTest(){
        assertThatThrownBy(() -> service.getById(null)).isInstanceOf(IllegalArgumentException.class);
   }

    @Test
    void updatesTheTitleOfAnExistingListing() {
        FixedListing existing = new FixedListing(UUID.randomUUID(), "fiets", "goed fiets", new BigDecimal("30.00"), ListingStatus.ACTIVE, Instant.now());
        listingRepository.saveListing(existing);

        FixedListing updated = service.update(existing.getId(),"mirror", "clear mirror", new BigDecimal("14.00"));
        assertThat(listingRepository.findById(existing.getId()).orElseThrow().getTitle()).isEqualTo("mirror");
        assertThat(listingRepository.findById(updated.getId()).orElseThrow().getTitle()).isEqualTo("mirror");
    }

    @Test
    void returnEntityNotFoundExceptionTest(){
        UUID randomId = UUID.randomUUID();
        ThrowingCallable updateUnknownListing = () -> service.update(randomId, "mirror", "clear mirror", new BigDecimal("14.00"));
        assertThatThrownBy(updateUnknownListing).isInstanceOf(ListingNotFoundException.class);
        assertThatThrownBy(updateUnknownListing).hasMessageContaining(randomId.toString());
    }

    @Test
    void deletesTheListingByIdTest(){
        FixedListing listing = service.execute("fiets", "goed fiets", new BigDecimal("30.00"));
        service.delete(listing.getId());
        assertThat(listingRepository.findById(listing.getId())).isEmpty();
    }

    @Test
    void deletesAListingWithWrongIdTest(){
        assertThatThrownBy(() -> service.delete(UUID.randomUUID())).isInstanceOf(ListingNotFoundException.class);
    }
}

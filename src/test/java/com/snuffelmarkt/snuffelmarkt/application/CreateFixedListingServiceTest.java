package com.snuffelmarkt.snuffelmarkt.application;

import com.snuffelmarkt.snuffelmarkt.domain.listing.FixedListing;
import com.snuffelmarkt.snuffelmarkt.domain.listing.FixedListingRepository;
import com.snuffelmarkt.snuffelmarkt.domain.listing.ListingStatus;
import com.snuffelmarkt.snuffelmarkt.infrastructure.persistence.InMemoryFixedListingRepository;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

class CreateFixedListingServiceTest {

    @Test
    void createAFixedListing() {
        FixedListingRepository listingRepository = new InMemoryFixedListingRepository();
        CreateFixedListingService listingService = new CreateFixedListingService(listingRepository);
        FixedListing listing = listingService.execute("fiets", "goed fiets", new BigDecimal("30.00"));

        assertThat(listing.getTitle()).isEqualTo("fiets");
        assertThat(listing.getDescription()).isEqualTo("goed fiets");
        assertThat(listing.getPrice()).isEqualByComparingTo("30.00");
        assertThat(listing.getStatus()).isEqualTo(ListingStatus.ACTIVE);
        assertThat(listing.getId()).isNotNull();
        assertThat(listing.getCreatedAt()).isNotNull();
        assertThat(listingRepository.findAll()).contains(listing);
    }
}

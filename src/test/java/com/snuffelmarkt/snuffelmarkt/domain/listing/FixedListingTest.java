package com.snuffelmarkt.snuffelmarkt.domain.listing;

import com.snuffelmarkt.snuffelmarkt.application.CreateFixedListingService;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class FixedListingTest {

    private FixedListing listing;

    @BeforeEach
    void SetUp(){
        UUID id = UUID.randomUUID();
        Instant createdAt = Instant.now();
        listing = new FixedListing(id, "fiets", "goed fiets",new BigDecimal("30.00"), ListingStatus.ACTIVE, createdAt );
    }



    @Test
    void createsAFixedListingWithValidData() {
        UUID id = UUID.randomUUID();
        Instant createdAt = Instant.now();

        FixedListing listing = new FixedListing(
                id, "bike", "bike",
                new BigDecimal("150.00"), ListingStatus.ACTIVE, createdAt);

        assertThat(listing.getId()).isEqualTo(id);
        assertThat(listing.getTitle()).isEqualTo("bike");
        assertThat(listing.getDescription()).isEqualTo("bike");
        assertThat(listing.getPrice()).isEqualByComparingTo("150.00");
        assertThat(listing.getStatus()).isEqualTo(ListingStatus.ACTIVE);
        assertThat(listing.getCreatedAt()).isEqualTo(createdAt);
    }


    // rejectANonPositivePrice
    // rejectABlankTitle
    @Test
    void rejectsANonPositivePrice() {
        assertThatThrownBy(() -> new FixedListing(
                UUID.randomUUID(), "bike", "A well-maintained vintage bike",
                BigDecimal.ZERO, ListingStatus.ACTIVE, Instant.now()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("price");
    }

    @Test
    void rejectsABlankTitle() {
        assertThatThrownBy(() -> new FixedListing(
                UUID.randomUUID(), " ", "A well-maintained vintage bike",
                new BigDecimal("150.00"), ListingStatus.ACTIVE, Instant.now()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("title");
    }
}

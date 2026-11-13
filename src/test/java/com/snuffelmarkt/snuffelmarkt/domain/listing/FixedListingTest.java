package com.snuffelmarkt.snuffelmarkt.domain.listing;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

import static com.snuffelmarkt.snuffelmarkt.domain.listing.FixedListingBuilder.aFixedListing;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class FixedListingTest {
    @Test
    void rejectsANonPositivePrice() {
        assertThatThrownBy(() -> aFixedListing().withPrice(BigDecimal.ZERO).build())
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("price");
    }

    @Test
    void rejectsABlankTitle() {
        assertThatThrownBy(() -> aFixedListing().withTitle(" ").build())
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("title");
    }
}

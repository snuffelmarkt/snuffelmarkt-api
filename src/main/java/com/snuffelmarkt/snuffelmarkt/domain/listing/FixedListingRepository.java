package com.snuffelmarkt.snuffelmarkt.domain.listing;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface FixedListingRepository {
    FixedListing saveListing(FixedListing listing);
    List<FixedListing> findAll();
    Optional<FixedListing> findById(UUID id);
    void deleteListing(UUID id);
}
// test for ci/cd

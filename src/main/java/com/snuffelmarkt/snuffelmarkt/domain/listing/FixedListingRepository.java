package com.snuffelmarkt.snuffelmarkt.domain.listing;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface FixedListingRepository {
    void saveListing(FixedListing listing);
    List<FixedListing> findAll();
    Optional<FixedListing> findById(UUID id);
    FixedListing updateListing(UUID id, FixedListing listing);
    void deleteListing(UUID id);
}

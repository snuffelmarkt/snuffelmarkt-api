package com.snuffelmarkt.snuffelmarkt.domain.listing;

import java.util.ArrayList;
import java.util.List;

public interface FixedListingRepository {
    void saveListing(FixedListing listing);
    List<FixedListing> findAll();
}

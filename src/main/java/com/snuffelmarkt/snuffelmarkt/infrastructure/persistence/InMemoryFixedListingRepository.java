package com.snuffelmarkt.snuffelmarkt.infrastructure.persistence;


import com.snuffelmarkt.snuffelmarkt.domain.listing.FixedListing;
import com.snuffelmarkt.snuffelmarkt.domain.listing.FixedListingRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class InMemoryFixedListingRepository implements FixedListingRepository {
    private final List<FixedListing> listings = new ArrayList<>();


    @Override
    public void saveListing(FixedListing listing) {
        if (listing == null){
            throw new IllegalArgumentException("listing can not be null");
        }
        listings.add(listing);
    }

    @Override
    public List<FixedListing> findAll() {
        return listings;
    }

    @Override
    public Optional<FixedListing> findById(UUID id){
        for (FixedListing listing : listings){
           if (listing.getId().equals(id)){
               return Optional.of(listing);
           }
        }
        return Optional.empty();
    }
}

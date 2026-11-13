package com.snuffelmarkt.snuffelmarkt.infrastructure.persistence;


import com.snuffelmarkt.snuffelmarkt.domain.listing.FixedListing;
import com.snuffelmarkt.snuffelmarkt.domain.listing.FixedListingRepository;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class InMemoryFixedListingRepository implements FixedListingRepository {
    private final Map<UUID,FixedListing> listings = new HashMap<>();


    @Override
    public FixedListing saveListing(FixedListing listing) {
        if (listing == null){
            throw new IllegalArgumentException("listing can not be null");
        }
        listings.put(listing.getId(), listing);
        return listing;
    }

    @Override
    public List<FixedListing> findAll() {
        return List.copyOf(listings.values());
    }

    @Override
    public Optional<FixedListing> findById(UUID id){
        if (id == null){
            throw new IllegalArgumentException("Id can't be null");
        }
        return Optional.ofNullable(listings.get(id));
    }

    @Override
    public void deleteListing(UUID id){
            listings.remove(id);
    }

}

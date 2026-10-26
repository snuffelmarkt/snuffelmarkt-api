package com.snuffelmarkt.snuffelmarkt.infrastructure.persistence;


import com.snuffelmarkt.snuffelmarkt.domain.listing.FixedListing;
import com.snuffelmarkt.snuffelmarkt.domain.listing.FixedListingRepository;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class InMemoryFixedListingRepository implements FixedListingRepository {
    private final Map<UUID,FixedListing> listings = new HashMap<>();


    @Override
    public void saveListing(FixedListing listing) {
        if (listing == null){
            throw new IllegalArgumentException("listing can not be null");
        }
        listings.put(listing.getId(), listing);
    }

    @Override
    public List<FixedListing> findAll() {
        return List.copyOf(listings.values());
    }

    @Override
    public Optional<FixedListing> findById(UUID id){
        for(FixedListing listing : listings.values()){
            if(listing.getId().equals(id)){
                return Optional.of(listing);
            }
        }
        return Optional.empty();
    }

    @Override
    public FixedListing updateListing(UUID id, FixedListing listing) {
        if(listing == null){
            throw new IllegalArgumentException("listing can not be null");
        }
        if (listings.containsKey(id)){
            listings.replace(id, listing);
            return listing;
        } else {
            throw new IllegalArgumentException(String.format("listing with id %s not found", id));
        }
    }

    @Override
    public void deleteListing(UUID id){
        if(listings.containsKey(id)){
            listings.remove(id);
        }
        else  {
            throw new IllegalArgumentException(String.format("listing with id %s not found", id));
        }
    }

}

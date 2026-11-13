package com.snuffelmarkt.snuffelmarkt.application;

import com.snuffelmarkt.snuffelmarkt.domain.exceptions.ListingNotFoundException;
import com.snuffelmarkt.snuffelmarkt.domain.listing.FixedListing;
import com.snuffelmarkt.snuffelmarkt.domain.listing.FixedListingRepository;
import com.snuffelmarkt.snuffelmarkt.domain.listing.ListingStatus;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
public class FixedListingService {
    private final FixedListingRepository fixedListingRepository;

    public FixedListingService(FixedListingRepository fixedListingRepository) {
        this.fixedListingRepository = fixedListingRepository;
    }

    public FixedListing execute(String title, String description, BigDecimal price){
        UUID uuid = UUID.randomUUID();
        Instant createdAt = Instant.now();

        FixedListing listing = new FixedListing(uuid, title, description, price, ListingStatus.ACTIVE, createdAt);
        fixedListingRepository.saveListing(listing);
        return listing;
    }

    public List<FixedListing> getAll(){
        return fixedListingRepository.findAll();
    }

    public FixedListing getById(UUID id){
        if (id == null){
            throw new IllegalArgumentException("id must not be null");
        }
        return fixedListingRepository.findById(id).orElseThrow(() -> new ListingNotFoundException(id));
    }

    public FixedListing update(UUID listingId, String title, String description, BigDecimal price) {
        FixedListing oldListing = fixedListingRepository.findById(listingId).orElseThrow(() -> new ListingNotFoundException(listingId));
        FixedListing updatedListing = new FixedListing(oldListing.getId(),  title, description, price, oldListing.getStatus(), oldListing.getCreatedAt());
       return fixedListingRepository.saveListing(updatedListing);
    }

    public void delete(UUID listingId) {
        fixedListingRepository.findById(listingId).orElseThrow(() -> new ListingNotFoundException(listingId));

        fixedListingRepository.deleteListing(listingId);
    }
}

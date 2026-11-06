package com.snuffelmarkt.snuffelmarkt.application;

import com.snuffelmarkt.snuffelmarkt.domain.listing.EntityNotFoundException;
import com.snuffelmarkt.snuffelmarkt.domain.listing.FixedListing;
import com.snuffelmarkt.snuffelmarkt.domain.listing.FixedListingRepository;
import com.snuffelmarkt.snuffelmarkt.domain.listing.ListingStatus;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class DuplicatedFixedListingService {
    private final FixedListingRepository repository;

    public DuplicatedFixedListingService(FixedListingRepository repository) {
        this.repository = repository;
    }

    public FixedListing execute(String title, String description, BigDecimal price){
        UUID uuid = UUID.randomUUID();
        Instant createdAt = Instant.now();

        FixedListing listing = new FixedListing(uuid, title, description, price, ListingStatus.ACTIVE, createdAt);
        repository.saveListing(listing);
        return listing;
    }

    public List<FixedListing> getAll(){
        return repository.findAll();
    }

    public Optional<FixedListing> getById(UUID id){
        if (id == null){
            throw new IllegalArgumentException("id must not be null");
        }
        return  repository.findById(id);
    }

    public FixedListing update(UUID listingId, String title, String description, BigDecimal price) {
        if (title == null || description == null || price == null){
            throw new IllegalArgumentException("The listing's values must not be null");
        }
        FixedListing oldListing = repository.findById(listingId).orElse(null);
        if (oldListing == null){
            throw new EntityNotFoundException(listingId);
        }
        FixedListing updatedListing = new FixedListing(oldListing.getId(),  title, description, price, oldListing.getStatus(), oldListing.getCreatedAt());
       return repository.updateListing(listingId, updatedListing);
    }

    public void delete(UUID listingId) {
        FixedListing listing = repository.findById(listingId).orElse(null);
        if (listing == null){
            throw new EntityNotFoundException(listingId);
        }
        repository.deleteListing(listingId);
    }
}

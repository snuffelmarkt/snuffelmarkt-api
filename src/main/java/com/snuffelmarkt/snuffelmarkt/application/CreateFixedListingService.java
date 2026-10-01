package com.snuffelmarkt.snuffelmarkt.application;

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
public class CreateFixedListingService {
    private final FixedListingRepository repository;

    public CreateFixedListingService(FixedListingRepository repository) {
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
}

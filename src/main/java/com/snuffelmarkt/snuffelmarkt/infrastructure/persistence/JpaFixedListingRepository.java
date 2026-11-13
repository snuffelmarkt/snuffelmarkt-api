package com.snuffelmarkt.snuffelmarkt.infrastructure.persistence;

import com.snuffelmarkt.snuffelmarkt.domain.listing.FixedListing;
import com.snuffelmarkt.snuffelmarkt.domain.listing.FixedListingRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class JpaFixedListingRepository implements FixedListingRepository {
    private final SpringDataFixedListingRepository jpaRepository;

    public JpaFixedListingRepository(SpringDataFixedListingRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public FixedListing saveListing(FixedListing listing) {
        if (listing == null) {
            throw new IllegalArgumentException("listing can not be null");
        }
        return jpaRepository.save(FixedListingEntity.fromDomain(listing)).toDomain();
    }

    @Override
    public List<FixedListing> findAll() {
        return jpaRepository.findAll().stream()
                .map(FixedListingEntity::toDomain)
                .toList();
    }

    @Override
    public Optional<FixedListing> findById(UUID id) {
        if (id == null) {
            throw new IllegalArgumentException("Id can't be null");
        }
        return jpaRepository.findById(id).map(FixedListingEntity::toDomain);
    }

    @Override
    public void deleteListing(UUID id) {
        jpaRepository.deleteById(id);
    }
}

package com.snuffelmarkt.snuffelmarkt.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

interface SpringDataFixedListingRepository extends JpaRepository<FixedListingEntity, UUID> {
}

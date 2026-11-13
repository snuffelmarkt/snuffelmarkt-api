package com.snuffelmarkt.snuffelmarkt.infrastructure.persistence;

import com.snuffelmarkt.snuffelmarkt.domain.listing.FixedListing;
import com.snuffelmarkt.snuffelmarkt.domain.listing.FixedListingRepository;
import com.snuffelmarkt.snuffelmarkt.domain.listing.ListingStatus;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.UUID;

@Component
public class ListingSeeder implements ApplicationRunner {
    private final FixedListingRepository repository;

    public ListingSeeder(FixedListingRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(ApplicationArguments args) {
        if (!repository.findAll().isEmpty()) {
            return;
        }
        seed("Gazelle stadsfiets", "Degelijke damesfiets, 7 versnellingen, nieuwe banden.", "185.00", 1);
        seed("IKEA Billy boekenkast", "Wit, 80x202 cm. Zelf ophalen in Eindhoven.", "25.00", 2);
        seed("PlayStation 5", "Met twee controllers en FIFA. Werkt perfect.", "350.00", 3);
        seed("Vintage leren fauteuil", "Cognac kleur, jaren 70, kleine slijtage op de armleuning.", "120.00", 5);
        seed("Philips Senseo", "Koffiezetapparaat, rood, inclusief 20 pads.", "15.00", 8);
        seed("Kinderwagen Joolz Day+", "Compleet met reiswieg en regenhoes.", "275.00", 12);
    }

    private void seed(String title, String description, String price, int daysAgo) {
        repository.saveListing(new FixedListing(
                UUID.randomUUID(),
                title,
                description,
                new BigDecimal(price),
                ListingStatus.ACTIVE,
                Instant.now().minus(daysAgo, ChronoUnit.DAYS)
        ));
    }
}

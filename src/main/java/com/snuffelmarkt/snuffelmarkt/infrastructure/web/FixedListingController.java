package com.snuffelmarkt.snuffelmarkt.infrastructure.web;

import com.snuffelmarkt.snuffelmarkt.application.CreateFixedListingService;
import com.snuffelmarkt.snuffelmarkt.domain.listing.EntityNotFoundException;
import com.snuffelmarkt.snuffelmarkt.domain.listing.FixedListing;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/listings")
public class FixedListingController {

    private final CreateFixedListingService createFixedListingService;

    public FixedListingController(CreateFixedListingService createFixedListingService) {
        this.createFixedListingService = createFixedListingService;
    }

    private FixedListingResponse toResponse(FixedListing listing) {
        return new FixedListingResponse(
                listing.getId(), listing.getTitle(), listing.getDescription(),
                listing.getPrice(), listing.getStatus(), listing.getCreatedAt());
    }

    @GetMapping
    public ResponseEntity<List<FixedListingResponse>> read(){
        List<FixedListingResponse> responses = new ArrayList<>();

        List<FixedListing> listings = createFixedListingService.getAll();
        for (FixedListing listing : listings){
            responses.add(toResponse(listing));
        }
        return ResponseEntity.ok(responses);
    }

    @PostMapping
    public ResponseEntity<FixedListingResponse> create(@Valid @RequestBody FixedListingRequest request) {
        FixedListing listing = createFixedListingService.execute(
                request.title(), request.description(), request.price());

        FixedListingResponse response = toResponse(listing);
        return ResponseEntity.created(URI.create("/listings/" + listing.getId())).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<FixedListingResponse> readById(@PathVariable UUID id){
        Optional<FixedListing> listing = createFixedListingService.getById(id);

        return listing.map(this::toResponse)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<FixedListingResponse> update(@PathVariable UUID id, @RequestBody FixedListingRequest request) {
        try {
            FixedListing updatedListing = createFixedListingService.update(id, request.title(), request.description(), request.price());
            FixedListingResponse response = toResponse(updatedListing);
            return ResponseEntity.ok(response);
        } catch (EntityNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<FixedListingResponse> delete(@PathVariable UUID id){
        try {
            createFixedListingService.delete(id);
            return ResponseEntity.noContent().build();
        } catch (EntityNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }

}

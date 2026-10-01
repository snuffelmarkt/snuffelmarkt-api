package com.snuffelmarkt.snuffelmarkt.infrastructure.web;

import com.snuffelmarkt.snuffelmarkt.application.CreateFixedListingService;
import com.snuffelmarkt.snuffelmarkt.domain.listing.FixedListing;
import com.snuffelmarkt.snuffelmarkt.domain.listing.ListingStatus;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.hamcrest.Matchers.hasSize;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(FixedListingController.class)
class FixedListingControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private CreateFixedListingService createFixedListingService;

    private UUID id;
    private FixedListing firstListing;
    private FixedListing secondListing;

    @BeforeEach
    void setUp() {
        id = UUID.randomUUID();
        firstListing = new FixedListing(id, "fiets", "goed fiets",
                new BigDecimal("30.00"), ListingStatus.ACTIVE, Instant.now());
        secondListing =new FixedListing(UUID.randomUUID(), "lamp", "werkende lamp",
                new BigDecimal("10.00"), ListingStatus.ACTIVE, Instant.now());
    }

    @Test
    void createsAFixedListing() throws Exception {
        when(createFixedListingService.execute("fiets", "goed fiets", new BigDecimal("30.00")))
                .thenReturn(firstListing);

        mockMvc.perform(post("/listings")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"title": "fiets", "description": "goed fiets", "price": 30.00}
                                """))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", "/listings/" + id))
                .andExpect(jsonPath("$.id").value(id.toString()))
                .andExpect(jsonPath("$.title").value("fiets"))
                .andExpect(jsonPath("$.description").value("goed fiets"))
                .andExpect(jsonPath("$.price").value(30.00))
                .andExpect(jsonPath("$.status").value("ACTIVE"))
                .andExpect(jsonPath("$.createdAt").exists());
    }

    @Test
    void getsAllFixedListings() throws Exception {
        when(createFixedListingService.getAll()).thenReturn(List.of(firstListing, secondListing));

        mockMvc.perform(get("/listings"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].id").value(firstListing.getId().toString()))
                .andExpect(jsonPath("$[0].title").value("fiets"))
                .andExpect(jsonPath("$[0].price").value(30.00))
                .andExpect(jsonPath("$[1].id").value(secondListing.getId().toString()))
                .andExpect(jsonPath("$[1].title").value("lamp"))
                .andExpect(jsonPath("$[1].price").value(10.00));
    }

    @Test
    void getFixedListingById() throws Exception {
        when(createFixedListingService.getById(id)).thenReturn(Optional.of(firstListing));

        mockMvc.perform(get("/listings/" + id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(id.toString()))
                .andExpect(jsonPath("$.title").value("fiets"))
                .andExpect(jsonPath("$.description").value("goed fiets"))
                .andExpect(jsonPath("$.price").value(30.00))
                .andExpect(jsonPath("$.status").value("ACTIVE"))
                .andExpect(jsonPath("$.createdAt").exists());
    }

    @Test
    void getFixedListingByIdReturnsNotFoundWhenMissing() throws Exception {
        UUID unknownId = UUID.randomUUID();
        when(createFixedListingService.getById(unknownId)).thenReturn(Optional.empty());

        mockMvc.perform(get("/listings/" + unknownId))
                .andExpect(status().isNotFound());
    }
}

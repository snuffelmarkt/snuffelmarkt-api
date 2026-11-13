package com.snuffelmarkt.snuffelmarkt.infrastructure.web;

import com.snuffelmarkt.snuffelmarkt.application.FixedListingService;
import com.snuffelmarkt.snuffelmarkt.domain.exceptions.ListingNotFoundException;
import com.snuffelmarkt.snuffelmarkt.domain.listing.FixedListing;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.json.JsonMapper;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

import static com.snuffelmarkt.snuffelmarkt.domain.listing.FixedListingBuilder.aFixedListing;
import static org.hamcrest.Matchers.hasSize;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(FixedListingController.class)
class FixedListingControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private FixedListingService fixedListingService;

    private UUID id;
    private FixedListing firstListing;
    private FixedListing secondListing;
    @Autowired
    private JsonMapper jsonMapper;

    @BeforeEach
    void setUp() {
        id = UUID.randomUUID();
        firstListing = aFixedListing().withId(id).build();
        secondListing = aFixedListing().withTitle("lamp").withDescription("werkende lamp")
                .withPrice(new BigDecimal("10.00")).build();
    }

    @Test
    void createsAFixedListing() throws Exception {
        when(fixedListingService.create("fiets", "goede fiets", new BigDecimal("30.00")))
                .thenReturn(firstListing);

        mockMvc.perform(post("/listings")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"title": "fiets", "description": "goede fiets", "price": 30.00}
                                """))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", "/listings/" + id))
                .andExpect(jsonPath("$.id").value(id.toString()))
                .andExpect(jsonPath("$.title").value("fiets"))
                .andExpect(jsonPath("$.description").value("goede fiets"))
                .andExpect(jsonPath("$.price").value(30.00))
                .andExpect(jsonPath("$.status").value("ACTIVE"))
                .andExpect(jsonPath("$.createdAt").exists());
    }

    @Test
    void getsAllFixedListings() throws Exception {
        when(fixedListingService.getAll()).thenReturn(List.of(firstListing, secondListing));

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
        when(fixedListingService.getById(id)).thenReturn(firstListing);

        mockMvc.perform(get("/listings/" + id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(id.toString()))
                .andExpect(jsonPath("$.title").value("fiets"))
                .andExpect(jsonPath("$.description").value("goede fiets"))
                .andExpect(jsonPath("$.price").value(30.00))
                .andExpect(jsonPath("$.status").value("ACTIVE"))
                .andExpect(jsonPath("$.createdAt").exists());
    }

    @Test
    void getFixedListingByIdReturnsNotFoundWhenMissing() throws Exception {
        UUID unknownId = UUID.randomUUID();
        when(fixedListingService.getById(unknownId)).thenThrow(new ListingNotFoundException(unknownId));

        mockMvc.perform(get("/listings/" + unknownId))
                .andExpect(status().isNotFound());
    }

    @Test
    void updateFixedListingById() throws Exception {
       FixedListingRequest fixedListingRequest = new FixedListingRequest("bike", "nice bike", new BigDecimal("30.00"));
       FixedListing updatedListing = aFixedListing()
               .withId(firstListing.getId())
               .withTitle(fixedListingRequest.title())
               .withDescription(fixedListingRequest.description())
               .withPrice(fixedListingRequest.price())
               .withStatus(firstListing.getStatus())
               .withCreatedAt(firstListing.getCreatedAt())
               .build();
       when(fixedListingService.update(firstListing.getId(),fixedListingRequest.title(), fixedListingRequest.description(), fixedListingRequest.price())).thenReturn(updatedListing);

       mockMvc.perform(put("/listings/" + id).contentType(MediaType.APPLICATION_JSON).content(jsonMapper.writeValueAsString(fixedListingRequest))).andExpect(status().isOk())
               .andExpect(jsonPath("$.id").value(updatedListing.getId().toString()))
               .andExpect(jsonPath("$.title").value(fixedListingRequest.title()))
               .andExpect(jsonPath("$.description").value(fixedListingRequest.description()))
               .andExpect(jsonPath("$.price").value(30.00))
               .andExpect(jsonPath("$.status").value("ACTIVE"))
               .andExpect(jsonPath("$.createdAt").exists());

    }

   @Test
   void updateReturnsTheCorrectExceptionTitle() throws Exception {
        final UUID randomId = UUID.randomUUID();
        FixedListingRequest fixedListingRequest = new FixedListingRequest("bike", "nice bike", new BigDecimal("30.00"));
        when(fixedListingService.update(randomId,fixedListingRequest.title(), fixedListingRequest.description(), fixedListingRequest.price())).thenThrow(new ListingNotFoundException(randomId));

       mockMvc.perform(put("/listings/" + randomId)
                .contentType(MediaType.APPLICATION_JSON).content(jsonMapper.writeValueAsString(fixedListingRequest))).andExpect(status().isNotFound());
   }

    @Test
    void rejectBlankTitleListingTest() throws Exception {
        FixedListingRequest fixedListingRequest = new FixedListingRequest("", "nice bike", new BigDecimal("30.00"));
        mockMvc.perform(post("/listings").contentType(MediaType.APPLICATION_JSON).content(jsonMapper.writeValueAsString(fixedListingRequest)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void rejectBlankTitleOnUpdateTest() throws Exception {
        FixedListingRequest fixedListingRequest = new FixedListingRequest("", "nice bike", new BigDecimal("30.00"));
        mockMvc.perform(put("/listings/" + id).contentType(MediaType.APPLICATION_JSON).content(jsonMapper.writeValueAsString(fixedListingRequest)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void rejectWorstPossibleListingTest() throws Exception {
        String title = "Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod tempor incididunt ut labore et dolore magna aliq";
        FixedListingRequest fixedListingRequest = new FixedListingRequest(title, "", new BigDecimal("-30.00"));

        mockMvc.perform(post("/listings").contentType(MediaType.APPLICATION_JSON).content(jsonMapper.writeValueAsString(fixedListingRequest)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void deleteFixedListingByIdTest() throws Exception {
        mockMvc.perform(delete("/listings/" + id)).andExpect(status().isNoContent());

        verify(fixedListingService).delete(id);
    }

    @Test
    void deleteFixedListingWithWrongIdTest() throws Exception {
        final UUID randomId = UUID.randomUUID();
        doThrow(new ListingNotFoundException(randomId)).when(fixedListingService).delete(randomId);

        mockMvc.perform(delete("/listings/" + randomId)).andExpect(status().isNotFound());
    }
}

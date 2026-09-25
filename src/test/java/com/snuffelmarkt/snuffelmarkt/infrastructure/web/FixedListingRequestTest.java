package com.snuffelmarkt.snuffelmarkt.infrastructure.web;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.json.JsonTest;
import org.springframework.boot.test.json.JacksonTester;

import java.io.IOException;
import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

@JsonTest
class FixedListingRequestTest {

    @Autowired
    private JacksonTester<FixedListingRequest> json;

    @Test
    void serializesToJson() throws IOException {
        FixedListingRequest request = new FixedListingRequest(
                "Vintage bike", "A well-maintained vintage bike", new BigDecimal("150.00"));

        assertThat(json.write(request)).extractingJsonPathStringValue("$.title")
                .isEqualTo("Vintage bike");
        assertThat(json.write(request)).extractingJsonPathStringValue("$.description")
                .isEqualTo("A well-maintained vintage bike");
        assertThat(json.write(request)).extractingJsonPathNumberValue("$.price")
                .isEqualTo(150.00);
    }

    @Test
    void deserializesFromJson() throws IOException {
        String content = """
                {"title": "Vintage bike", "description": "A well-maintained vintage bike", "price": 150.00}
                """;

        FixedListingRequest request = json.parse(content).getObject();

        assertThat(request.title()).isEqualTo("Vintage bike");
        assertThat(request.description()).isEqualTo("A well-maintained vintage bike");
        assertThat(request.price()).isEqualByComparingTo("150.00");
    }
}

package com.snuffelmarkt.snuffelmarkt.infrastructure.web;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record FixedListingRequest(
        @NotBlank @Size(max = 100) String title,
        @NotBlank @Size(max = 1000) String description,
        @NotNull @Positive @Digits(integer = 8, fraction = 2) BigDecimal price) {
}

package com.snuffelmarkt.snuffelmarkt.infrastructure.web;

import java.math.BigDecimal;

public record FixedListingRequest(String title, String description, BigDecimal price) {
}

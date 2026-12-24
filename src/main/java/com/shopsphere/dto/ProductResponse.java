package com.shopsphere.dto;

import java.math.BigDecimal;

public record ProductResponse(
        Long id, Long categoryId, String categoryName, String name, String description,
        String specifications, BigDecimal price, String imageUrl, int stock,
        boolean featured, boolean active, double averageRating) {
}

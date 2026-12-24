package com.shopsphere.dto;

import java.time.LocalDateTime;

public record ReviewResponse(
        String customerName, int rating, String comment, LocalDateTime createdAt) {
}

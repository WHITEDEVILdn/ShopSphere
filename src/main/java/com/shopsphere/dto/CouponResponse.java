package com.shopsphere.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record CouponResponse(
        Long id, String code, BigDecimal discountPercent, BigDecimal minOrderAmount,
        LocalDate expiresOn, boolean active) {
}

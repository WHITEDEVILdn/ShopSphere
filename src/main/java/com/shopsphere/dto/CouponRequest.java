package com.shopsphere.dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;

public record CouponRequest(
        @NotBlank @Size(max = 30) String code,
        @NotNull @DecimalMin("0.01") @DecimalMax("100") BigDecimal discountPercent,
        @NotNull @DecimalMin("0") BigDecimal minOrderAmount,
        @NotNull @Future LocalDate expiresOn,
        boolean active) {
}

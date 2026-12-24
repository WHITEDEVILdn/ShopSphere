package com.shopsphere.dto;

import java.math.BigDecimal;

public record CartItemResponse(
        ProductResponse product, int quantity, BigDecimal lineTotal) {
}

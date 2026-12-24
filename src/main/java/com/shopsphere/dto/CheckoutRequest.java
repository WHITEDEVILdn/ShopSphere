package com.shopsphere.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import com.shopsphere.entity.PaymentMethod;

public record CheckoutRequest(
        @NotBlank @Size(max = 100) String shippingName,
        @NotBlank @Pattern(regexp = "[6-9][0-9]{9}") String shippingPhone,
        @NotBlank @Size(max = 255) String shippingAddress,
        @NotBlank @Size(max = 80) String shippingCity,
        @NotBlank @Size(max = 80) String shippingState,
        @NotBlank @Pattern(regexp = "[1-9][0-9]{5}") String shippingPincode,
        @NotNull PaymentMethod paymentMethod,
        @Size(max = 30) String couponCode) {
}

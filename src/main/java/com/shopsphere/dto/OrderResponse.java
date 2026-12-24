package com.shopsphere.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import com.shopsphere.entity.OrderStatus;
import com.shopsphere.entity.PaymentMethod;

public record OrderResponse(
        String reference, OrderStatus status, PaymentMethod paymentMethod,
        BigDecimal subtotal, BigDecimal discount, BigDecimal total, String couponCode,
        String shippingName, String shippingPhone, String shippingAddress, String shippingCity,
        String shippingState, String shippingPincode, LocalDateTime createdAt,
        List<OrderItemResponse> items) {
}

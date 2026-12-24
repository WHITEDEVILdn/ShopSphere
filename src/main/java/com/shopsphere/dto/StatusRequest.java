package com.shopsphere.dto;

import jakarta.validation.constraints.NotNull;
import com.shopsphere.entity.OrderStatus;

public record StatusRequest(
        @NotNull OrderStatus status) {
}

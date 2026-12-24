package com.shopsphere.dto;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

public record DashboardResponse(
        long totalProducts, long totalCustomers, long totalOrders, BigDecimal deliveredRevenue,
        long pendingOrders, long deliveredOrders, List<ProductResponse> lowStock,
        Map<String, BigDecimal> monthlySales, Map<String, Long> statusCounts,
        Map<String, Long> bestSellers, List<OrderResponse> recentOrders) {
}

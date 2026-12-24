package com.shopsphere.controller;

import com.shopsphere.dto.*;
import com.shopsphere.entity.*;
import com.shopsphere.service.*;
import jakarta.validation.Valid;
import java.util.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/orders")
public class AdminOrderController {
    private final OrderService orders;
    public AdminOrderController(OrderService orders) { this.orders = orders; }

    @GetMapping
    public List<OrderResponse> all(@RequestParam(required = false) OrderStatus status,
            @RequestParam(defaultValue = "") String search) { return orders.all(status, search); }
    @GetMapping("/{reference}")
    public OrderResponse one(@PathVariable String reference) { return orders.any(reference); }
    @PatchMapping("/{reference}/status")
    public OrderResponse status(@PathVariable String reference, @Valid @RequestBody StatusRequest body) {
        return orders.changeStatus(reference, body.status());
    }
}

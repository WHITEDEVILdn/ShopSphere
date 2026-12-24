package com.shopsphere.controller;

import com.shopsphere.dto.*;
import com.shopsphere.service.*;
import jakarta.validation.Valid;
import java.security.Principal;
import java.util.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderService orders;
    public OrderController(OrderService orders) { this.orders = orders; }

    @GetMapping
    public List<OrderResponse> history(Principal me) { return orders.history(me.getName()); }
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public OrderResponse place(Principal me, @Valid @RequestBody CheckoutRequest body) { return orders.place(me.getName(), body); }
    @GetMapping("/{reference}")
    public OrderResponse one(Principal me, @PathVariable String reference) { return orders.own(me.getName(), reference); }
    @PostMapping("/{reference}/cancel")
    public OrderResponse cancel(Principal me, @PathVariable String reference) { return orders.cancel(me.getName(), reference); }
}

package com.shopsphere.controller;

import com.shopsphere.dto.*;
import com.shopsphere.service.*;
import jakarta.validation.Valid;
import java.security.Principal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
public class CartController {
    private final CartService cart;
    public CartController(CartService cart) { this.cart = cart; }

    @GetMapping
    public CartResponse view(Principal me) { return cart.view(me.getName()); }
    @PostMapping
    public CartResponse add(Principal me, @Valid @RequestBody CartRequest body) { return cart.save(me.getName(), body.productId(), body.quantity(), true); }
    @PutMapping("/{productId}")
    public CartResponse update(Principal me, @PathVariable Long productId, @Valid @RequestBody CartRequest body) {
        return cart.save(me.getName(), productId, body.quantity(), false);
    }
    @DeleteMapping("/{productId}")
    public CartResponse remove(Principal me, @PathVariable Long productId) { return cart.remove(me.getName(), productId); }
}

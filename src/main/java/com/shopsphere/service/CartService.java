package com.shopsphere.service;

import com.shopsphere.dto.*;
import com.shopsphere.entity.*;
import com.shopsphere.exception.*;
import com.shopsphere.repository.*;
import java.math.*;
import org.springframework.http.*;
import org.springframework.stereotype.*;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class CartService {
    private final CartItemRepository carts;
    private final ProductRepository products;
    private final UserService users;
    private final DtoMapper mapper;
    public CartService(CartItemRepository carts, ProductRepository products, UserService users, DtoMapper mapper) {
        this.carts = carts; this.products = products; this.users = users; this.mapper = mapper;
    }
    public CartResponse view(String email) {
        var lines = carts.findByUserId(users.find(email).getId()).stream().map(i -> new CartItemResponse(
            mapper.product(i.getProduct()), i.getQuantity(), lineTotal(i))).toList();
        BigDecimal subtotal = lines.stream().map(CartItemResponse::lineTotal).reduce(BigDecimal.ZERO, BigDecimal::add);
        int count = lines.stream().mapToInt(CartItemResponse::quantity).sum();
        return new CartResponse(lines, count, subtotal, BigDecimal.ZERO, subtotal);
    }
    /** add=true increases the quantity; add=false replaces it. */
    public CartResponse save(String email, Long productId, int quantity, boolean add) {
        User user = users.find(email);
        Product product = products.findById(productId)
            .filter(p -> p.isActive() && p.getCategory().isActive())
            .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Product is unavailable"));
        CartItem item = carts.findByUserIdAndProductId(user.getId(), productId).orElseGet(CartItem::new);
        long wanted = add ? (long) item.getQuantity() + quantity : quantity;
        if (wanted > product.getStock()) throw new ApiException(HttpStatus.CONFLICT, "Only " + product.getStock() + " in stock");
        item.setUser(user); item.setProduct(product); item.setQuantity((int) wanted);
        carts.save(item);
        return view(email);
    }
    public CartResponse remove(String email, Long productId) {
        carts.findByUserIdAndProductId(users.find(email).getId(), productId).ifPresent(carts::delete);
        return view(email);
    }
    private BigDecimal lineTotal(CartItem i) {
        return i.getProduct().getPrice().multiply(BigDecimal.valueOf(i.getQuantity()));
    }
}

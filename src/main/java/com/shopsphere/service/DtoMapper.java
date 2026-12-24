package com.shopsphere.service;

import com.shopsphere.dto.*;
import com.shopsphere.entity.*;
import com.shopsphere.repository.*;
import org.springframework.stereotype.*;

/** Converts entities to DTOs. Call inside a transaction (lazy relations). */
@Component
public class DtoMapper {
    private final ReviewRepository reviews;
    public DtoMapper(ReviewRepository reviews) { this.reviews = reviews; }

    public UserResponse user(User u) {
        return new UserResponse(u.getId(), u.getFullName(), u.getEmail(), u.getPhone(), u.getAddress(),
            u.getCity(), u.getState(), u.getPincode(), u.getRole());
    }
    public CategoryResponse category(Category c) {
        return new CategoryResponse(c.getId(), c.getName(), c.getDescription(), c.isActive());
    }
    public ProductResponse product(Product p) {
        return new ProductResponse(p.getId(), p.getCategory().getId(), p.getCategory().getName(), p.getName(),
            p.getDescription(), p.getSpecifications(), p.getPrice(), p.getImageUrl(), p.getStock(),
            p.isFeatured(), p.isActive(), reviews.averageRating(p.getId()));
    }
    public OrderResponse order(Order o) {
        var items = o.getItems().stream().map(i -> new OrderItemResponse(i.getProduct().getId(),
            i.getProductName(), i.getUnitPrice(), i.getQuantity())).toList();
        return new OrderResponse(o.getReference(), o.getStatus(), o.getPaymentMethod(), o.getSubtotal(),
            o.getDiscount(), o.getTotal(), o.getCouponCode(), o.getShippingName(), o.getShippingPhone(),
            o.getShippingAddress(), o.getShippingCity(), o.getShippingState(), o.getShippingPincode(),
            o.getCreatedAt(), items);
    }
}

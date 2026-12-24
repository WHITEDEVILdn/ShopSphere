package com.shopsphere.service;

import com.shopsphere.dto.*;
import com.shopsphere.entity.*;
import com.shopsphere.exception.*;
import com.shopsphere.repository.*;
import java.math.*;
import java.util.*;
import org.springframework.http.*;
import org.springframework.stereotype.*;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class OrderService {
    private final OrderRepository orders;
    private final CartItemRepository carts;
    private final UserService users;
    private final CouponService coupons;
    private final DtoMapper mapper;
    public OrderService(OrderRepository orders, CartItemRepository carts, UserService users, CouponService coupons, DtoMapper mapper) {
        this.orders = orders; this.carts = carts; this.users = users; this.coupons = coupons; this.mapper = mapper;
    }
    /** One transaction: any exception rolls back stock, order and cart together. */
    public OrderResponse place(String email, CheckoutRequest r) {
        User user = users.find(email);
        List<CartItem> cart = carts.findByUserId(user.getId());
        if (cart.isEmpty()) throw new ApiException(HttpStatus.BAD_REQUEST, "Your cart is empty");
        Order order = new Order();
        BigDecimal subtotal = BigDecimal.ZERO;
        for (CartItem line : cart) {
            Product p = line.getProduct();
            if (!p.isActive() || !p.getCategory().isActive() || p.getStock() < line.getQuantity())
                throw new ApiException(HttpStatus.CONFLICT, "Not enough stock for " + p.getName());
            p.setStock(p.getStock() - line.getQuantity()); // @Version detects conflicting updates
            OrderItem item = new OrderItem();
            item.setProduct(p); item.setProductName(p.getName());
            item.setUnitPrice(p.getPrice()); item.setQuantity(line.getQuantity());
            order.addItem(item);
            subtotal = subtotal.add(p.getPrice().multiply(BigDecimal.valueOf(line.getQuantity())));
        }
        BigDecimal discount = coupons.discount(r.couponCode(), subtotal);
        order.setReference("SS-" + UUID.randomUUID().toString().replace("-", "").substring(0, 16).toUpperCase());
        order.setUser(user); order.setPaymentMethod(r.paymentMethod());
        order.setSubtotal(subtotal); order.setDiscount(discount); order.setTotal(subtotal.subtract(discount));
        order.setCouponCode(discount.signum() > 0 ? r.couponCode().trim().toUpperCase() : null);
        order.setShippingName(r.shippingName()); order.setShippingPhone(r.shippingPhone());
        order.setShippingAddress(r.shippingAddress()); order.setShippingCity(r.shippingCity());
        order.setShippingState(r.shippingState()); order.setShippingPincode(r.shippingPincode());
        orders.save(order);
        carts.deleteAll(cart);
        return mapper.order(order);
    }
    public List<OrderResponse> history(String email) {
        return orders.findByUserIdOrderByCreatedAtDesc(users.find(email).getId()).stream().map(mapper::order).toList();
    }
    public OrderResponse own(String email, String reference) { return mapper.order(ownOrder(email, reference)); }

    public OrderResponse cancel(String email, String reference) {
        return move(ownOrder(email, reference), OrderStatus.CANCELLED);
    }
    public List<OrderResponse> all(OrderStatus status, String search) {
        String text = search.toLowerCase();
        return orders.findAll().stream()
            .filter(o -> status == null || o.getStatus() == status)
            .filter(o -> (o.getReference() + " " + o.getShippingName()).toLowerCase().contains(text))
            .map(mapper::order).toList();
    }
    public OrderResponse any(String reference) { return mapper.order(byReference(reference)); }

    public OrderResponse changeStatus(String reference, OrderStatus next) { return move(byReference(reference), next); }

    private OrderResponse move(Order order, OrderStatus next) {
        if (!order.getStatus().canMoveTo(next))
            throw new ApiException(HttpStatus.CONFLICT, "Cannot change " + order.getStatus() + " to " + next);
        if (next == OrderStatus.CANCELLED && !order.isStockRestored()) {
            order.getItems().forEach(i -> i.getProduct().setStock(i.getProduct().getStock() + i.getQuantity()));
            order.setStockRestored(true);
        }
        order.setStatus(next);
        return mapper.order(order);
    }
    private Order ownOrder(String email, String reference) {
        return orders.findByReferenceAndUserId(reference, users.find(email).getId()).orElseThrow(this::missing);
    }
    private Order byReference(String reference) { return orders.findByReference(reference).orElseThrow(this::missing); }
    private ApiException missing() { return new ApiException(HttpStatus.NOT_FOUND, "Order not found"); }
}

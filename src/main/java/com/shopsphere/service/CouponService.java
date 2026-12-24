package com.shopsphere.service;

import com.shopsphere.entity.*;
import com.shopsphere.exception.*;
import com.shopsphere.repository.*;
import java.math.*;
import java.math.RoundingMode;
import java.time.LocalDate;
import org.springframework.http.*;
import org.springframework.stereotype.*;

@Service
public class CouponService {
    private final CouponRepository coupons;
    public CouponService(CouponRepository coupons) { this.coupons = coupons; }

    /** Discount in rupees; zero when no code is given. */
    public BigDecimal discount(String code, BigDecimal subtotal) {
        if (code == null || code.isBlank()) return BigDecimal.ZERO;
        Coupon c = coupons.findByCodeIgnoreCase(code.trim()).orElseThrow(() -> bad("Invalid coupon code"));
        if (!c.isActive() || c.getExpiresOn().isBefore(LocalDate.now())) throw bad("Coupon is inactive or expired");
        if (subtotal.compareTo(c.getMinOrderAmount()) < 0) throw bad("Minimum order is Rs. " + c.getMinOrderAmount());
        return subtotal.multiply(c.getDiscountPercent()).divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
    }
    private ApiException bad(String message) { return new ApiException(HttpStatus.BAD_REQUEST, message); }
}

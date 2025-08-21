package com.ajaysarwade.service;

import com.ajaysarwade.model.Coupon;

public interface CouponService {

    Coupon createCoupon(Coupon coupon);

    boolean validateCoupon(String code, double orderAmount,Long userId);

    void markCouponAsUsed(String code, Long userId);
}

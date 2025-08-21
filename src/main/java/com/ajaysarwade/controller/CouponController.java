package com.ajaysarwade.controller;

import com.ajaysarwade.model.Coupon;
import com.ajaysarwade.service.CouponService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/coupon")
public class CouponController {

    private final CouponService couponService;

    @PostMapping("/create")
    public ResponseEntity<Coupon> createCoupon(@RequestBody Coupon coupon){
        return ResponseEntity.ok(couponService.createCoupon(coupon));
    }

    @PostMapping("/validate")
    public  ResponseEntity<Boolean> validateCoupon( @RequestParam String code,
                                                    @RequestParam double orderAmount,
                                                    @RequestParam Long userId){
        boolean valid = couponService.validateCoupon(code, orderAmount, userId);
        return ResponseEntity.ok(valid);
    }

    @PostMapping("/mark-used")
    public ResponseEntity<String> markCouponAsUsed(
            @RequestParam String code,
            @RequestParam Long userId) {

        couponService.markCouponAsUsed(code, userId);
        return ResponseEntity.ok("Coupon marked as used");
    }
}

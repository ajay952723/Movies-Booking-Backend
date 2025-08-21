package com.ajaysarwade.serviceimpl;

import com.ajaysarwade.model.Coupon;
import com.ajaysarwade.model.User;
import com.ajaysarwade.repository.CouponRepository;
import com.ajaysarwade.repository.UserRepository;
import com.ajaysarwade.service.CouponService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class CouponServiceImpl implements CouponService {

    private final CouponRepository couponRepository;
    private final UserRepository userRepository;

    @Override
    public Coupon createCoupon(Coupon coupon) {

        return couponRepository.save(coupon);
    }

    @Override
    public boolean validateCoupon(String code, double orderAmount, Long userId) {
        Coupon coupon=couponRepository.findByCode(code).
                orElseThrow(()-> new RuntimeException("Coupon not found"));
        if (!coupon.isActive()) return  false;

        LocalDate today = LocalDate.now();
        if  (today.isBefore(coupon.getValidtityStartDate()) || today.isAfter(coupon.getValidtityEndDate())) {
            return false;
        }

        if (orderAmount< coupon.getMinimumOrderValue()){
            return false;
        }

        User user = userRepository.findById(userId).
                orElseThrow(()-> new RuntimeException("User not found"));

        return !coupon.getUsedByUsers().contains(user);
    }

    @Override
    public void markCouponAsUsed(String code, Long userId) {

        Coupon coupon=couponRepository.findByCode(code).
                orElseThrow(() -> new RuntimeException("Coupon not found"));

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        coupon.getUsedByUsers().add(user);
        couponRepository.save(coupon);

    }
}

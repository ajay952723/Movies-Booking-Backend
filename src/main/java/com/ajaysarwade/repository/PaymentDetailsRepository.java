package com.ajaysarwade.repository;

import com.ajaysarwade.model.PaymentDetails;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PaymentDetailsRepository extends JpaRepository<PaymentDetails,Long> {

    Optional<PaymentDetails> findByRazorpayPaymentLinkId(String linkId);
    Optional<PaymentDetails> findByRazorpayPaymentId(String razorpayPaymentId);

}

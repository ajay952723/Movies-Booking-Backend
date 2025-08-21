package com.ajaysarwade.service;

import com.ajaysarwade.model.Payment;
import com.ajaysarwade.response.PaymentLinkResponse;
import com.razorpay.RazorpayException;

public interface PaymentService {

    PaymentLinkResponse createRazorpayPaymentLink(Long userId, Long bookingId) throws RazorpayException;

    Payment proceedPaymentOrder(String paymentLinkId, String paymentStatus, String gatewayPaymentId);

    Payment getPaymentOrderById(Long paymentId);

    Payment getPaymentOrderByGatewayPaymentId(String gatewayPaymentId);
}

package com.ajaysarwade.serviceimpl;

import com.ajaysarwade.domain.BookingStatus;
import com.ajaysarwade.domain.PaymentStatus;
import com.ajaysarwade.domain.PaymentType;
import com.ajaysarwade.exception.BookingNotFoundException;
import com.ajaysarwade.exception.PaymentNotFoundException;
import com.ajaysarwade.model.Booking;
import com.ajaysarwade.model.Payment;
import com.ajaysarwade.model.PaymentDetails;
import com.ajaysarwade.repository.BookingRepository;
import com.ajaysarwade.repository.PaymentDetailsRepository;
import com.ajaysarwade.repository.PaymentRepository;
import com.ajaysarwade.response.PaymentLinkResponse;
import com.ajaysarwade.service.PaymentService;
import com.razorpay.PaymentLink;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import lombok.RequiredArgsConstructor;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.math.BigDecimal;
import java.util.Base64;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;
    private final BookingRepository bookingRepository;
    private final PaymentDetailsRepository paymentDetailsRepository;

    @Value("${razorpay.api.key}")
    private String apiKey;

    @Value("${razorpay.api.secret}")
    private String apiSecret;

    @Override
    @Transactional
    public PaymentLinkResponse createRazorpayPaymentLink(Long userId, Long bookingId) throws RazorpayException {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new BookingNotFoundException("Booking not found for ID: " + bookingId));

        RazorpayClient razorpayClient = new RazorpayClient(apiKey, apiSecret);

        long amountInPaise = booking.getTotalPrice().multiply(BigDecimal.valueOf(100)).longValue();

        JSONObject options = new JSONObject();
        options.put("amount", amountInPaise);
        options.put("currency", "INR");
        options.put("description", "Movie Ticket Booking");

        JSONObject customer = new JSONObject();
        customer.put("name", booking.getUser().getFirstName() + " " + booking.getUser().getLastName());
        customer.put("email", booking.getUser().getEmail());
        options.put("customer", customer);

        JSONObject notify = new JSONObject();
        notify.put("sms", true);
        notify.put("email", true);
        options.put("notify", notify);

        options.put("callback_url", "http://localhost:9090/api/payment/callback");
        options.put("callback_method", "get");

        PaymentLink paymentLink = razorpayClient.paymentLink.create(options);

        Payment payment = new Payment();
        payment.setBooking(booking);
        payment.setAmount(booking.getTotalPrice());
        payment.setPaymentType(PaymentType.RAZORPAY);
        payment.setPaymentStatus(PaymentStatus.PENDING);
        paymentRepository.save(payment);

        PaymentDetails details = new PaymentDetails();
        details.setPayment(payment);
        details.setGatewayPaymentId(null);
        details.setRazorpayPaymentLinkId(paymentLink.get("id"));
        details.setRazorpayPaymentReferenceLinkId(paymentLink.get("short_url"));
        details.setRazorpayPaymentLinkStatus("PENDING");
        details.setStatus(PaymentStatus.PENDING);
        paymentDetailsRepository.save(details);

        PaymentLinkResponse response = new PaymentLinkResponse();
        response.setPayment_link_id(paymentLink.get("id"));
        response.setPayment_link_url(paymentLink.get("short_url"));
        return response;
    }

    @Override
    @Transactional
    public Payment proceedPaymentOrder(String paymentLinkId, String paymentStatus, String gatewayPaymentId) {
        PaymentDetails paymentDetails = paymentDetailsRepository
                .findByRazorpayPaymentLinkId(paymentLinkId)
                .orElseThrow(() -> new RuntimeException("Payment link not found"));

        paymentDetails.setRazorpayPaymentLinkStatus(paymentStatus);
        // Important: set both gatewayPaymentId and razorpayPaymentId
        paymentDetails.setGatewayPaymentId(gatewayPaymentId);
        paymentDetails.setRazorpayPaymentId(gatewayPaymentId);
        paymentDetails.setStatus(paymentStatus.equalsIgnoreCase("paid") ? PaymentStatus.SUCCESS : PaymentStatus.FAILED);
        paymentDetailsRepository.save(paymentDetails);

        Payment payment = paymentDetails.getPayment();

        if (paymentStatus.equalsIgnoreCase("paid")) {
            Booking booking = payment.getBooking();
            booking.setStatus(BookingStatus.CONFIRMED);
            bookingRepository.save(booking);
        }

        return payment;
    }

    @Override
    public Payment getPaymentOrderById(Long paymentId) {
        return paymentRepository.findById(paymentId)
                .orElseThrow(() -> new PaymentNotFoundException("Payment not found for ID: " + paymentId));
    }

    @Override
    public Payment getPaymentOrderByGatewayPaymentId(String gatewayPaymentId) {
        return paymentDetailsRepository.findByRazorpayPaymentId(gatewayPaymentId)
                .map(PaymentDetails::getPayment)
                .orElseThrow(() -> new PaymentNotFoundException("Payment not found for Gateway ID: " + gatewayPaymentId));
    }

    /**
     * Verifies Razorpay signature
     */
    public boolean verifySignature(String paymentLinkId, String paymentId, String signature) {
        try {
            String payload = paymentLinkId + "|" + paymentId;
            String expectedSignature = hmacSha256(payload, apiSecret);
            return expectedSignature.equals(signature);
        } catch (Exception e) {
            return false;
        }
    }

    private String hmacSha256(String data, String secret) throws Exception {
        Mac mac = Mac.getInstance("HmacSHA256");
        SecretKeySpec secretKeySpec = new SecretKeySpec(secret.getBytes(), "HmacSHA256");
        mac.init(secretKeySpec);
        byte[] digest = mac.doFinal(data.getBytes());
        return Base64.getEncoder().encodeToString(digest);
    }
}

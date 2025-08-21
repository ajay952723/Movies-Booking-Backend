//package com.ajaysarwade.controller;
//
//import com.ajaysarwade.model.Payment;
//import com.ajaysarwade.response.ApiResponse;
//import com.ajaysarwade.response.PaymentLinkResponse;
//import com.ajaysarwade.service.PaymentService;
//import com.razorpay.RazorpayException;
//import lombok.RequiredArgsConstructor;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//@RestController
//@RequestMapping("/api/payment")
//@RequiredArgsConstructor
//public class PaymentController {
//
//    private final PaymentService paymentService;
//
//
//    @PostMapping("/create-link")
//    public ResponseEntity<ApiResponse<PaymentLinkResponse>> createPaymentLink(
//            @RequestParam Long userId,
//            @RequestParam Long bookingId) throws RazorpayException {
//
//        PaymentLinkResponse response = paymentService.createRazorpayPaymentLink(userId, bookingId);
//        return ResponseEntity.ok(new ApiResponse<>("Payment link created", true, response));
//    }
//
//
//    @PostMapping("/proceed")
//    public ResponseEntity<ApiResponse<Payment>> proceedPayment(
//            @RequestParam String paymentLinkId,
//            @RequestParam String paymentStatus,
//            @RequestParam String gatewayPaymentId) {
//
//        Payment payment = paymentService.proceedPaymentOrder(paymentLinkId, paymentStatus, gatewayPaymentId);
//        return ResponseEntity.ok(new ApiResponse<>("Payment processed", true, payment));
//    }
//
//
//    @GetMapping("/{id}")
//    public ResponseEntity<ApiResponse<Payment>> getPaymentById(@PathVariable Long id) {
//        Payment payment = paymentService.getPaymentOrderById(id);
//        return ResponseEntity.ok(new ApiResponse<>("Payment fetched", true, payment));
//    }
//
//
//    @GetMapping("/gateway/{paymentId}")
//    public ResponseEntity<ApiResponse<Payment>> getPaymentByGatewayId(@PathVariable String paymentId) {
//        Payment payment = paymentService.getPaymentOrderByGatewayPaymentId(paymentId);
//        return ResponseEntity.ok(new ApiResponse<>("Payment fetched by gateway ID", true, payment));
//    }
//
//    @GetMapping("/callback")
//    public ResponseEntity<String> handleRazorpayCallback(
//            @RequestParam("razorpay_payment_id") String paymentId,
//            @RequestParam("razorpay_payment_link_id") String paymentLinkId,
//            @RequestParam("razorpay_payment_link_status") String paymentStatus,
//            @RequestParam(value = "razorpay_signature", required = false) String signature) {
//
//        // Optionally, you can verify the signature if needed for extra security
//
//        paymentService.proceedPaymentOrder(paymentLinkId, paymentStatus, paymentId);
//
//        // Redirect or display a confirmation message
//        return ResponseEntity.ok("Payment successful. Thank you!");
//    }
//
//
//}

package com.ajaysarwade.controller;

import com.ajaysarwade.model.Payment;
import com.ajaysarwade.response.ApiResponse;
import com.ajaysarwade.response.PaymentLinkResponse;
import com.ajaysarwade.service.PaymentService;
import com.razorpay.RazorpayException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payment")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    /**
     * Create Razorpay Payment Link
     */
    @PostMapping("/create-link")
    public ResponseEntity<ApiResponse<PaymentLinkResponse>> createPaymentLink(
            @RequestParam Long userId,
            @RequestParam Long bookingId) throws RazorpayException {

        PaymentLinkResponse response = paymentService.createRazorpayPaymentLink(userId, bookingId);
        return ResponseEntity.ok(new ApiResponse<>("Payment link created", true, response));
    }

    /**
     * Manual proceed payment (not from Razorpay callback)
     */
    @PostMapping("/proceed")
    public ResponseEntity<ApiResponse<Payment>> proceedPayment(
            @RequestParam String paymentLinkId,
            @RequestParam String paymentStatus,
            @RequestParam String gatewayPaymentId) {

        Payment payment = paymentService.proceedPaymentOrder(paymentLinkId, paymentStatus, gatewayPaymentId);
        return ResponseEntity.ok(new ApiResponse<>("Payment processed", true, payment));
    }

    /**
     * Get Payment by internal ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Payment>> getPaymentById(@PathVariable Long id) {
        Payment payment = paymentService.getPaymentOrderById(id);
        return ResponseEntity.ok(new ApiResponse<>("Payment fetched", true, payment));
    }

    /**
     * Get Payment by Gateway Payment ID
     */
    @GetMapping("/gateway/{paymentId}")
    public ResponseEntity<ApiResponse<Payment>> getPaymentByGatewayId(@PathVariable String paymentId) {
        Payment payment = paymentService.getPaymentOrderByGatewayPaymentId(paymentId);
        return ResponseEntity.ok(new ApiResponse<>("Payment fetched by gateway ID", true, payment));
    }

    /**
     * Razorpay Callback after payment
     */
    @GetMapping("/callback")
    public ResponseEntity<Void> handleRazorpayCallback(
            @RequestParam("razorpay_payment_id") String razorpayPaymentId,
            @RequestParam("razorpay_payment_link_id") String paymentLinkId,
            @RequestParam("razorpay_payment_link_status") String paymentStatus,
            @RequestParam(value = "razorpay_signature", required = false) String signature) {

        // Optional: Verify payment signature for security
        /*
        if (!paymentService.verifySignature(paymentLinkId, razorpayPaymentId, signature)) {
            throw new IllegalStateException("Invalid payment signature");
        }
        */

        // Update payment & booking status
        paymentService.proceedPaymentOrder(paymentLinkId, paymentStatus, razorpayPaymentId);

        // Redirect to frontend orders page
        return ResponseEntity.status(HttpStatus.FOUND)
                .header("Location", "http://localhost:5173/my-orders")
                .build();
    }
}

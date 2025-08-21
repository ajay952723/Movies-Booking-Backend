package com.ajaysarwade.model;

import com.ajaysarwade.domain.PaymentStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PaymentDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String gatewayPaymentId;;
    private String razorpayPaymentLinkId;
    private String razorpayPaymentReferenceLinkId;
    private String razorpayPaymentLinkStatus;
    private String razorpayPaymentId;

    @Enumerated(EnumType.STRING)
    private PaymentStatus status;

    @OneToOne
    @JoinColumn(name = "payment_id", unique = true)
    private Payment payment;
}

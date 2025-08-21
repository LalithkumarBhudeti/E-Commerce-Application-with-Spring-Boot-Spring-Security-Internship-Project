package com.lalith.ecom.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "payments")
@Data
@NoArgsConstructor
@AllArgsConstructor

public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long paymentId;

    @OneToOne(mappedBy = "payment",cascade = {CascadeType.PERSIST,CascadeType.MERGE})
    private Order order;

    @NotBlank
    @Size(min = 5, message = "Payment method should be min 5 characters")
    private String paymentMethod;

    private String pgPaymentId;
    private String pgPaymentStatus;
    private String pgPaymentMessage;
    private String pgPaymentResponse;
    private String pgName;

    //custom constuctor

    public Payment(String paymentMethod, String pgPaymentId, String pgPaymentStatus, String pgPaymentMessage, String pgName) {
        this.paymentMethod = paymentMethod;
        this.pgPaymentId = pgPaymentId;
        this.pgPaymentStatus = pgPaymentStatus;
        this.pgPaymentMessage = pgPaymentMessage;
        this.pgName = pgName;
    }
}

package org.example.service;

import org.example.Entities.Bill;
import org.example.Entities.Order;
import org.example.Entities.Payment;

public class CheckoutService {
    private final BillingService billingService;
    private final PaymentService paymentService;

    public CheckoutService(BillingService billingService, PaymentService paymentService) {
        if (billingService == null) { throw new IllegalArgumentException("Billing service can not be null.");}
        if (paymentService == null) { throw new IllegalArgumentException("Payment service can not be null.");}
        this.billingService = billingService;
        this.paymentService = paymentService;
    }

    public Payment checkout(Order order, double amountReceived) {
        Bill bill = billingService.createBill(order);
        return paymentService.processPayment(bill, amountReceived);
    }
}
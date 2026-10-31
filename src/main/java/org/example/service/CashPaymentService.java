package org.example.service;

import org.example.Entities.Bill;
import org.example.Entities.Payment;
import org.example.Entities.PaymentMethod;
import org.example.Entities.PaymentStatus;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CashPaymentService implements PaymentService {
    private static final double TOLERANCE = 0.001;

    private final List<Payment> payments = new ArrayList<>();

    @Override
    public Payment processPayment(Bill bill, double amountReceived) {
        if (bill == null) { throw new IllegalArgumentException("Bill can not be null."); }
        double amountDue = bill.getFinalTotal();
        PaymentStatus status = isValid(amountReceived, amountDue) ? PaymentStatus.PAID: PaymentStatus.FAILED;
        Payment payment = new Payment(bill.getOrderId(), amountDue, amountReceived, PaymentMethod.CASH, status);
        payments.add(payment);
        return payment;
    }

    public List<Payment> getPayments() { return Collections.unmodifiableList(payments); }

    private boolean isValid(double amountReceived, double amountDue) { return amountReceived > 0 && amountReceived + TOLERANCE >= amountDue; }
}
package org.example.service;

import org.example.Entities.Bill;
import org.example.Entities.Payment;

public interface PaymentService {

    Payment processPayment(Bill bill, double amountReceived);
}
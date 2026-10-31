package org.example.Entities;

public class Payment {

    private final String orderId;
    private final double amountDue;
    private final double amountReceived;
    private final PaymentMethod method;
    private final PaymentStatus status;

    public Payment(String orderId, double amountDue, double amountReceived, PaymentMethod method, PaymentStatus status) {
        if (method == null || status == null) {throw new IllegalArgumentException("Payment method and status are required.");}
        this.orderId = orderId;
        this.amountDue = amountDue;
        this.amountReceived = amountReceived;
        this.method = method;
        this.status = status;
    }

    public String getOrderId() { return orderId; }

    public double getAmountDue() { return amountDue; }

    public double getAmountReceived() { return amountReceived; }

    public PaymentMethod getMethod() { return method; }

    public PaymentStatus getStatus() { return status; }

    public double getChange() {
        if (status == PaymentStatus.PAID) { return Math.max(0.0, amountReceived - amountDue);}
        return 0.0;
    }
}
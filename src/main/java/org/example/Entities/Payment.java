package org.example.Entities;

/**
 * Immutable record of one payment attempt for an order.
 * <p>
 * Every attempt is stored, whether it succeeded ({@link PaymentStatus#PAID})
 * or was rejected ({@link PaymentStatus#FAILED}), so the payment status
 * of an order is always recorded.
 */
public class Payment {

    /**
     * Id of the order this payment belongs to.
     */
    private final String orderId;

    /**
     * Amount the customer had to pay (final total of the bill).
     */
    private final double amountDue;

    /**
     * Amount the customer actually handed over.
     */
    private final double amountReceived;

    /**
     * How the customer paid.
     */
    private final PaymentMethod method;

    /**
     *  Result of the attempt: paid or failed.
     */
    private final PaymentStatus status;

    /**
     * Creates a payment record
     * @param orderId id of the order being paid
     * @param amountDue amount that had to be paid
     * @param amountReceived amount handed over by the customer
     * @param method payment method, must not be {@code null}
     * @param status result of the attempt, must not be {@code null}
     * @throws IllegalArgumentException if {@code method} or {@code status} is {@code null}
     */
    public Payment(String orderId, double amountDue, double amountReceived, PaymentMethod method, PaymentStatus status) {
        if (method == null || status == null) {throw new IllegalArgumentException("Payment method and status are required.");}
        this.orderId = orderId;
        this.amountDue = amountDue;
        this.amountReceived = amountReceived;
        this.method = method;
        this.status = status;
    }

    /**
     * Returns the id of the order this payment belongs to.
     *
     * @return the order id
     */
    public String getOrderId() { return orderId; }

    /**
     * Returns the amount that had to be paid.
     * @return the amount due.
     * */
    public double getAmountDue() { return amountDue; }

    /**
     * Returns the amount the customer handed over.
     * @return the amount received.
     * */
    public double getAmountReceived() { return amountReceived; }

    /**
     * Returns the payment method used.
     * @return the payment method
     */
    public PaymentMethod getMethod() { return method; }

    /**
     * Returns the result of this payment attempt.
     * @return {@link PaymentStatus#PAID} or {@link PaymentStatus#FAILED}
     */
    public PaymentStatus getStatus() { return status; }

    /**
     * Calculates the change to give back to the customer.
     * @return the received amount minus the due amount when the payment is paid (never negative), or {@code 0.0} when the payment failed
     */
    public double getChange() {
        if (status == PaymentStatus.PAID) { return Math.max(0.0, amountReceived - amountDue);}
        return 0.0;
    }
}
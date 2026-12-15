package sandbox.payment;

import sandbox.exception.ValidationException;
import sandbox.validation.InputValidator;

import java.math.BigDecimal;
import java.util.UUID;

public final class PaymentService {
    private static final BigDecimal MAX_PAYMENT_USD = new BigDecimal("10000.00");

    public record Receipt(UUID transactionId, String orderId, BigDecimal amountUsd) {
    }

    /** Issues a simulated receipt without contacting a payment provider. */
    public Receipt processPaymentTransaction(String orderId, BigDecimal amountUsd) {
        String order = InputValidator.trimmedText("orderId", orderId, 64);
        BigDecimal amount = InputValidator.requireWholeCents("amountUsd", amountUsd);

        if (amount.signum() <= 0) {
            throw new ValidationException("amountUsd", "must be positive");
        }
        if (amount.compareTo(MAX_PAYMENT_USD) > 0) {
            throw new ValidationException("amountUsd", "exceeds the transaction limit");
        }

        return new Receipt(UUID.randomUUID(), order, amount);
    }
}

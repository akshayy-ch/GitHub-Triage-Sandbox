package sandbox.validation;

import sandbox.exception.ValidationException;

import java.math.BigDecimal;
import java.math.RoundingMode;

public final class InputValidator {
    private InputValidator() {
    }

    public static String requireText(String field, String value) {
        if (value == null || value.isBlank()) {
            throw new ValidationException(field, "is required");
        }
        return value;
    }

    public static String trimmedText(String field, String value, int maxLength) {
        String text = requireText(field, value).strip();
        if (text.length() > maxLength) {
            throw new ValidationException(field, "exceeds " + maxLength + " characters");
        }
        return text;
    }

    public static BigDecimal requireWholeCents(String field, BigDecimal value) {
        if (value == null) {
            throw new ValidationException(field, "is required");
        }

        try {
            return value.setScale(2, RoundingMode.UNNECESSARY);
        } catch (ArithmeticException ex) {
            throw new ValidationException(field, "must be a whole number of cents");
        }
    }
}

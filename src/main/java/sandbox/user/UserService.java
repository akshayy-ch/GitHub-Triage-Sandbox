package sandbox.user;

import sandbox.exception.ValidationException;
import sandbox.validation.InputValidator;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;

public final class UserService {
    private static final Pattern LOCAL_PART = Pattern.compile("[a-z0-9._%+-]+");
    private static final Pattern DOMAIN_LABEL =
            Pattern.compile("[a-z0-9](?:[a-z0-9-]{0,61}[a-z0-9])?");

    private final Map<String, User> usersByEmail = new HashMap<>();

    public record User(String displayName, String email) {
    }

    public User registerUser(String displayName, String email) {
        String name = InputValidator.trimmedText("displayName", displayName, 80);
        String address = validateEmail(email);
        User user = new User(name, address);

        if (usersByEmail.putIfAbsent(address, user) != null) {
            throw new ValidationException("email", "is already registered");
        }
        return user;
    }

    /** Login and registration use the same case-insensitive email key. */
    public static String validateEmail(String email) {
        String address = InputValidator.trimmedText("email", email, 254)
                .toLowerCase(Locale.ROOT);
        int separator = address.indexOf('@');
        if (separator < 1 || separator > 64) {
            throw invalidEmail();
        }

        String local = address.substring(0, separator);
        if (!LOCAL_PART.matcher(local).matches() || local.startsWith(".")
                || local.endsWith(".") || local.contains("..")) {
            throw invalidEmail();
        }

        String domain = address.substring(separator + 1);
        if (!domain.contains(".")) {
            throw invalidEmail();
        }
        for (String label : domain.split("\\.", -1)) {
            if (!DOMAIN_LABEL.matcher(label).matches()) {
                throw invalidEmail();
            }
        }
        return address;
    }

    private static ValidationException invalidEmail() {
        return new ValidationException("email", "must be a valid email address");
    }
}

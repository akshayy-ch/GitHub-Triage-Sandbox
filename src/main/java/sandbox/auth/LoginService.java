package sandbox.auth;

import sandbox.exception.ValidationException;
import sandbox.user.UserService;
import sandbox.validation.InputValidator;

import java.util.Objects;
import java.util.function.BiPredicate;

public final class LoginService {
    private final BiPredicate<String, String> credentialMatcher;

    public LoginService(BiPredicate<String, String> credentialMatcher) {
        this.credentialMatcher = Objects.requireNonNull(credentialMatcher);
    }

    /** Malformed input raises a validation error. A credential mismatch returns false. */
    public boolean validateLoginCredentials(String email, String password) {
        String address = UserService.validateEmail(email);
        branchExclusiveValidation(password);

        // Preserve leading and trailing spaces when matching the password.
        return credentialMatcher.test(address, password);
    }

    private static void branchExclusiveValidation(String password) {
        InputValidator.requireText("password", password);
        if (password.length() > 128) {
            throw new ValidationException("password", "exceeds 128 characters");
        }
    }
}

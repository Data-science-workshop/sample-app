import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

class TokenValidatorTest {

    @Test
    void validTokenIsAccepted() {
        assertTrue(TokenValidator.isValid("Bearer demo-token-123", "demo-token-123"));
    }

    @Test
    void wrongTokenIsRejected() {
        assertFalse(TokenValidator.isValid("Bearer wrong-token", "demo-token-123"));
    }

    @Test
    void missingHeaderIsRejected() {
        assertFalse(TokenValidator.isValid(null, "demo-token-123"));
    }
}
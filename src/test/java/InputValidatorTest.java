import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

class InputValidatorTest {

    @Test
    void headerWithoutBearerPrefixIsMalformed() {
        assertTrue(InputValidator.isMalformed("Basic abc123"));
    }

    @Test
    void missingHeaderIsNotMalformed() {
        assertFalse(InputValidator.isMalformed(null));
    }

    @Test
    void properlyFormattedHeaderIsNotMalformed() {
        assertFalse(InputValidator.isMalformed("Bearer demo-token-123"));
    }
}
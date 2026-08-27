public class InputValidator {
    public static boolean isMalformed(String authHeader) {
        return authHeader != null && !authHeader.startsWith("Bearer ");
    }
}
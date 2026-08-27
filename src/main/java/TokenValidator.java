public class TokenValidator {
    public static boolean isValid(String authHeader, String validToken) {
        return authHeader != null && validToken != null && authHeader.equals("Bearer " + validToken);
    }
}
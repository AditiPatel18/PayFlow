package com.payflow.util;

import java.util.regex.Pattern;

/**
 * Utility class for user input validation, sanitization, and type safety checks.
 */
public class ValidationUtil {

    private static final Pattern EMAIL_PATTERN = Pattern.compile(
            "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$"
    );

    private static final Pattern USERNAME_PATTERN = Pattern.compile(
            "^[a-zA-Z0-9_]{3,30}$"
    );

    private ValidationUtil() {
        // Prevent instantiation
    }

    /**
     * Checks if string is null, empty, or whitespace-only.
     *
     * @param str input string
     * @return true if string is empty
     */
    public static boolean isEmpty(String str) {
        return str == null || str.trim().isEmpty();
    }

    /**
     * Validates email address format.
     *
     * @param email input email string
     * @return true if valid email format
     */
    public static boolean isValidEmail(String email) {
        if (isEmpty(email)) {
            return false;
        }
        return EMAIL_PATTERN.matcher(email.trim()).matches();
    }

    /**
     * Validates username string (alphanumeric, 3-30 chars).
     *
     * @param username input username
     * @return true if valid format
     */
    public static boolean isValidUsername(String username) {
        if (isEmpty(username)) {
            return false;
        }
        return USERNAME_PATTERN.matcher(username.trim()).matches();
    }

    /**
     * Sanitizes string input to prevent XSS attacks by escaping HTML characters.
     *
     * @param input user string input
     * @return sanitized string
     */
    public static String sanitizeInput(String input) {
        if (input == null) {
            return "";
        }
        return input.trim()
                .replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#x27;")
                .replace("/", "&#x2F;");
    }

    /**
     * Parses integer value safely with default fallback.
     *
     * @param input        string input
     * @param defaultValue fallback integer value
     * @return parsed integer or default value
     */
    public static int parseInt(String input, int defaultValue) {
        if (isEmpty(input)) {
            return defaultValue;
        }
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }

    /**
     * Parses double value safely with default fallback.
     *
     * @param input        string input
     * @param defaultValue fallback double value
     * @return parsed double or default value
     */
    public static double parseDouble(String input, double defaultValue) {
        if (isEmpty(input)) {
            return defaultValue;
        }
        try {
            return Double.parseDouble(input.trim());
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }
}

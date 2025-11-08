package org.example.util;

public class InputValidator {
    public static boolean isValidNumber(String input) {
        try {
            double d = Double.parseDouble(input);
            return d >= 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public static boolean isNotEmpty(String input) {
        return input != null && !input.trim().isEmpty();
    }
}

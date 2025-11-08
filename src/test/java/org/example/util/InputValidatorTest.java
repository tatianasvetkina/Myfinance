package org.example.util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class InputValidatorTest {

    @Test
    void validNumber_ShouldReturnTrue() {
        assertTrue(InputValidator.isValidNumber("10"));
    }

    @Test
    void negativeNumber_ShouldReturnFalse() {
        assertFalse(InputValidator.isValidNumber("-5"));
    }

    @Test
    void notNumber_ShouldReturnFalse() {
        assertFalse(InputValidator.isValidNumber("abc"));
    }

    @Test
    void notEmpty_ShouldReturnTrue() {
        assertTrue(InputValidator.isNotEmpty("data"));
    }

    @Test
    void empty_ShouldReturnFalse() {
        assertFalse(InputValidator.isNotEmpty(" "));
    }
}


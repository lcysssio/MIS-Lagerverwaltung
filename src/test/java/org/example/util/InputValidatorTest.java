package org.example.util;

import org.example.exception.InvalidProductException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit-Tests für die InputValidator Klasse.
 */
class InputValidatorTest {

    // ===== ProductId Validierung =====

    @Test
    void testValidateProductIdValid() {
        assertDoesNotThrow(() -> InputValidator.validateProductId("PROD-001"));
        assertDoesNotThrow(() -> InputValidator.validateProductId("prod_001"));
        assertDoesNotThrow(() -> InputValidator.validateProductId("PROD-001-A"));
    }

    @Test
    void testValidateProductIdNull() {
        assertThrows(InvalidProductException.class,
            () -> InputValidator.validateProductId(null));
    }

    @Test
    void testValidateProductIdEmpty() {
        assertThrows(InvalidProductException.class,
            () -> InputValidator.validateProductId(""));
    }

    @Test
    void testValidateProductIdBlank() {
        assertThrows(InvalidProductException.class,
            () -> InputValidator.validateProductId("   "));
    }

    @Test
    void testValidateProductIdTooLong() {
        String longId = "A".repeat(51);
        assertThrows(InvalidProductException.class,
            () -> InputValidator.validateProductId(longId));
    }

    @Test
    void testValidateProductIdInvalidChars() {
        assertThrows(InvalidProductException.class,
            () -> InputValidator.validateProductId("PROD@001"));
        assertThrows(InvalidProductException.class,
            () -> InputValidator.validateProductId("PROD 001"));
    }

    // ===== ProductName Validierung =====

    @Test
    void testValidateProductNameValid() {
        assertDoesNotThrow(() -> InputValidator.validateProductName("Laptop"));
        assertDoesNotThrow(() -> InputValidator.validateProductName("Gaming Laptop Pro"));
    }

    @Test
    void testValidateProductNameNull() {
        assertThrows(InvalidProductException.class,
            () -> InputValidator.validateProductName(null));
    }

    @Test
    void testValidateProductNameEmpty() {
        assertThrows(InvalidProductException.class,
            () -> InputValidator.validateProductName(""));
    }

    @Test
    void testValidateProductNameBlank() {
        assertThrows(InvalidProductException.class,
            () -> InputValidator.validateProductName("   "));
    }

    @Test
    void testValidateProductNameTooLong() {
        String longName = "A".repeat(101);
        assertThrows(InvalidProductException.class,
            () -> InputValidator.validateProductName(longName));
    }

    // ===== Price Validierung =====

    @Test
    void testValidatePriceValid() {
        assertDoesNotThrow(() -> InputValidator.validatePrice(0.0));
        assertDoesNotThrow(() -> InputValidator.validatePrice(899.99));
        assertDoesNotThrow(() -> InputValidator.validatePrice(1000000.0));
    }

    @Test
    void testValidatePriceNegative() {
        assertThrows(InvalidProductException.class,
            () -> InputValidator.validatePrice(-1.0));
    }

    @Test
    void testValidatePriceTooHigh() {
        assertThrows(InvalidProductException.class,
            () -> InputValidator.validatePrice(1000001.0));
    }

    // ===== Quantity Validierung =====

    @Test
    void testValidateQuantityValid() {
        assertDoesNotThrow(() -> InputValidator.validateQuantity(0));
        assertDoesNotThrow(() -> InputValidator.validateQuantity(100));
        assertDoesNotThrow(() -> InputValidator.validateQuantity(999999));
    }

    @Test
    void testValidateQuantityNegative() {
        assertThrows(InvalidProductException.class,
            () -> InputValidator.validateQuantity(-1));
    }

    @Test
    void testValidateQuantityTooHigh() {
        assertThrows(InvalidProductException.class,
            () -> InputValidator.validateQuantity(1000000));
    }

    // ===== Category Validierung =====

    @Test
    void testValidateCategoryValid() {
        assertDoesNotThrow(() -> InputValidator.validateCategory("Elektronik"));
        assertDoesNotThrow(() -> InputValidator.validateCategory("Büro Zubehör"));
    }

    @Test
    void testValidateCategoryNull() {
        assertThrows(InvalidProductException.class,
            () -> InputValidator.validateCategory(null));
    }

    @Test
    void testValidateCategoryEmpty() {
        assertThrows(InvalidProductException.class,
            () -> InputValidator.validateCategory(""));
    }

    @Test
    void testValidateCategoryBlank() {
        assertThrows(InvalidProductException.class,
            () -> InputValidator.validateCategory("   "));
    }

    @Test
    void testValidateCategoryTooLong() {
        String longCategory = "A".repeat(101);
        assertThrows(InvalidProductException.class,
            () -> InputValidator.validateCategory(longCategory));
    }

    // ===== Threshold Validierung =====

    @Test
    void testValidateThresholdValid() {
        assertDoesNotThrow(() -> InputValidator.validateThreshold(0));
        assertDoesNotThrow(() -> InputValidator.validateThreshold(100));
    }

    @Test
    void testValidateThresholdNegative() {
        assertThrows(InvalidProductException.class,
            () -> InputValidator.validateThreshold(-1));
    }
}


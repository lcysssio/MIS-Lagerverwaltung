package org.example.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit-Tests für die InventoryItem Klasse.
 */
class InventoryItemTest {

    private Product product;
    private InventoryItem inventoryItem;

    @BeforeEach
    void setUp() {
        product = new Product("PROD-001", "Laptop", 899.99, "Elektronik");
        inventoryItem = new InventoryItem(product, 10);
    }

    @Test
    void testInventoryItemCreation() {
        assertEquals(product, inventoryItem.getProduct());
        assertEquals(10, inventoryItem.getQuantity());
    }

    @Test
    void testInventoryItemWithNegativeQuantity() {
        InventoryItem item = new InventoryItem(product, -5);
        assertEquals(0, item.getQuantity()); // Negativ wird auf 0 gesetzt
    }

    @Test
    void testSetQuantity() {
        inventoryItem.setQuantity(20);
        assertEquals(20, inventoryItem.getQuantity());
    }

    @Test
    void testSetNegativeQuantity() {
        inventoryItem.setQuantity(-5);
        assertEquals(0, inventoryItem.getQuantity());
    }

    @Test
    void testIncreaseQuantity() {
        inventoryItem.increaseQuantity(5);
        assertEquals(15, inventoryItem.getQuantity());
    }

    @Test
    void testIncreaseQuantityWithZero() {
        inventoryItem.increaseQuantity(0);
        assertEquals(10, inventoryItem.getQuantity()); // Keine Änderung
    }

    @Test
    void testIncreaseQuantityWithNegative() {
        inventoryItem.increaseQuantity(-5);
        assertEquals(10, inventoryItem.getQuantity()); // Negative Werte ignoriert
    }

    @Test
    void testDecreaseQuantitySuccess() {
        boolean result = inventoryItem.decreaseQuantity(3);
        assertTrue(result);
        assertEquals(7, inventoryItem.getQuantity());
    }

    @Test
    void testDecreaseQuantityInsufficientStock() {
        boolean result = inventoryItem.decreaseQuantity(20);
        assertFalse(result);
        assertEquals(10, inventoryItem.getQuantity()); // Keine Änderung
    }

    @Test
    void testDecreaseQuantityExact() {
        boolean result = inventoryItem.decreaseQuantity(10);
        assertTrue(result);
        assertEquals(0, inventoryItem.getQuantity());
    }

    @Test
    void testDecreaseQuantityWithZero() {
        boolean result = inventoryItem.decreaseQuantity(0);
        assertFalse(result);
        assertEquals(10, inventoryItem.getQuantity());
    }

    @Test
    void testDecreaseQuantityWithNegative() {
        boolean result = inventoryItem.decreaseQuantity(-5);
        assertFalse(result);
        assertEquals(10, inventoryItem.getQuantity());
    }

    @Test
    void testIsLowStockTrue() {
        assertTrue(inventoryItem.isLowStock(15)); // 10 < 15
    }

    @Test
    void testIsLowStockFalse() {
        assertFalse(inventoryItem.isLowStock(5)); // 10 >= 5
    }

    @Test
    void testIsLowStockEqual() {
        assertFalse(inventoryItem.isLowStock(10)); // 10 == 10
    }

    @Test
    void testToString() {
        String result = inventoryItem.toString();
        assertTrue(result.contains("PROD-001"));
        assertTrue(result.contains("Laptop"));
        assertTrue(result.contains("10"));
    }
}


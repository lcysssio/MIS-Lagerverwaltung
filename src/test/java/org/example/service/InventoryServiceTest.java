package org.example.service;

import org.example.exception.InvalidProductException;
import org.example.exception.InsufficientStockException;
import org.example.model.Inventory;
import org.example.model.InventoryItem;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit-Tests für die InventoryService Klasse.
 */
class InventoryServiceTest {

    private InventoryService service;
    private Inventory inventory;

    @BeforeEach
    void setUp() {
        inventory = new Inventory();
        service = new InventoryService(inventory);
    }

    // ===== Product Management Tests =====

    @Test
    void testAddProductSuccess() throws InvalidProductException {
        service.addProduct("PROD-001", "Laptop", 899.99, "Elektronik", 10);

        InventoryItem item = service.getProduct("PROD-001");
        assertNotNull(item);
        assertEquals("Laptop", item.getProduct().getName());
        assertEquals(10, item.getQuantity());
    }

    @Test
    void testAddProductDuplicate() throws InvalidProductException {
        service.addProduct("PROD-001", "Laptop", 899.99, "Elektronik", 10);

        assertThrows(InvalidProductException.class,
            () -> service.addProduct("PROD-001", "Desktop", 599.99, "Elektronik", 5));
    }

    @Test
    void testAddProductInvalidId() {
        assertThrows(InvalidProductException.class,
            () -> service.addProduct("", "Laptop", 899.99, "Elektronik", 10));
    }

    @Test
    void testAddProductInvalidName() {
        assertThrows(InvalidProductException.class,
            () -> service.addProduct("PROD-001", "", 899.99, "Elektronik", 10));
    }

    @Test
    void testAddProductInvalidPrice() {
        assertThrows(InvalidProductException.class,
            () -> service.addProduct("PROD-001", "Laptop", -100, "Elektronik", 10));
    }

    @Test
    void testAddProductInvalidQuantity() {
        assertThrows(InvalidProductException.class,
            () -> service.addProduct("PROD-001", "Laptop", 899.99, "Elektronik", -5));
    }

    @Test
    void testRemoveProductSuccess() throws InvalidProductException {
        service.addProduct("PROD-001", "Laptop", 899.99, "Elektronik", 10);
        service.removeProduct("PROD-001");

        assertNull(service.getProduct("PROD-001"));
    }

    @Test
    void testRemoveProductNotFound() {
        assertThrows(InvalidProductException.class,
            () -> service.removeProduct("NONEXISTENT"));
    }

    @Test
    void testUpdateProductSuccess() throws InvalidProductException {
        service.addProduct("PROD-001", "Laptop", 899.99, "Elektronik", 10);
        service.updateProduct("PROD-001", "Gaming Laptop", 1299.99, "Gaming");

        InventoryItem item = service.getProduct("PROD-001");
        assertEquals("Gaming Laptop", item.getProduct().getName());
        assertEquals(1299.99, item.getProduct().getPrice());
        assertEquals("Gaming", item.getProduct().getCategory());
    }

    @Test
    void testUpdateProductNotFound() {
        assertThrows(InvalidProductException.class,
            () -> service.updateProduct("NONEXISTENT", "Name", 100, "Category"));
    }

    @Test
    void testUpdateProductPartial() throws InvalidProductException {
        service.addProduct("PROD-001", "Laptop", 899.99, "Elektronik", 10);
        service.updateProduct("PROD-001", "Gaming Laptop", -1, null);

        InventoryItem item = service.getProduct("PROD-001");
        assertEquals("Gaming Laptop", item.getProduct().getName());
        assertEquals(899.99, item.getProduct().getPrice()); // Unchanged
        assertEquals("Elektronik", item.getProduct().getCategory()); // Unchanged
    }

    // ===== Stock Management Tests =====

    @Test
    void testAddStockSuccess() throws InvalidProductException {
        service.addProduct("PROD-001", "Laptop", 899.99, "Elektronik", 10);
        service.addStock("PROD-001", 5);

        assertEquals(15, service.getProduct("PROD-001").getQuantity());
    }

    @Test
    void testAddStockProductNotFound() {
        assertThrows(InvalidProductException.class,
            () -> service.addStock("NONEXISTENT", 5));
    }

    @Test
    void testAddStockInvalidQuantity() throws InvalidProductException {
        service.addProduct("PROD-001", "Laptop", 899.99, "Elektronik", 10);

        assertThrows(InvalidProductException.class,
            () -> service.addStock("PROD-001", -5));
    }

    @Test
    void testRemoveStockSuccess() throws InvalidProductException, InsufficientStockException {
        service.addProduct("PROD-001", "Laptop", 899.99, "Elektronik", 10);
        service.removeStock("PROD-001", 3);

        assertEquals(7, service.getProduct("PROD-001").getQuantity());
    }

    @Test
    void testRemoveStockInsufficientQuantity() throws InvalidProductException {
        service.addProduct("PROD-001", "Laptop", 899.99, "Elektronik", 10);

        assertThrows(InsufficientStockException.class,
            () -> service.removeStock("PROD-001", 20));
    }

    @Test
    void testRemoveStockProductNotFound() {
        assertThrows(InvalidProductException.class,
            () -> service.removeStock("NONEXISTENT", 5));
    }

    @Test
    void testRemoveStockExact() throws InvalidProductException, InsufficientStockException {
        service.addProduct("PROD-001", "Laptop", 899.99, "Elektronik", 10);
        service.removeStock("PROD-001", 10);

        assertEquals(0, service.getProduct("PROD-001").getQuantity());
    }

    @Test
    void testSetStockSuccess() throws InvalidProductException {
        service.addProduct("PROD-001", "Laptop", 899.99, "Elektronik", 10);
        service.setStock("PROD-001", 50);

        assertEquals(50, service.getProduct("PROD-001").getQuantity());
    }

    @Test
    void testSetStockZero() throws InvalidProductException {
        service.addProduct("PROD-001", "Laptop", 899.99, "Elektronik", 10);
        service.setStock("PROD-001", 0);

        assertEquals(0, service.getProduct("PROD-001").getQuantity());
    }

    @Test
    void testSetStockProductNotFound() {
        assertThrows(InvalidProductException.class,
            () -> service.setStock("NONEXISTENT", 50));
    }

    // ===== Query Tests =====

    @Test
    void testGetProductFound() throws InvalidProductException {
        service.addProduct("PROD-001", "Laptop", 899.99, "Elektronik", 10);

        InventoryItem item = service.getProduct("PROD-001");
        assertNotNull(item);
        assertEquals("Laptop", item.getProduct().getName());
    }

    @Test
    void testGetProductNotFound() {
        assertNull(service.getProduct("NONEXISTENT"));
    }

    @Test
    void testGetAllProductsEmpty() {
        assertTrue(service.getAllProducts().isEmpty());
    }

    @Test
    void testGetAllProductsMultiple() throws InvalidProductException {
        service.addProduct("PROD-001", "Laptop", 899.99, "Elektronik", 10);
        service.addProduct("PROD-002", "Mouse", 29.99, "Zubehör", 50);
        service.addProduct("PROD-003", "Keyboard", 79.99, "Zubehör", 30);

        assertEquals(3, service.getAllProducts().size());
    }

    @Test
    void testGetLowStockProductsEmpty() throws InvalidProductException {
        service.addProduct("PROD-001", "Laptop", 899.99, "Elektronik", 10);
        service.addProduct("PROD-002", "Mouse", 29.99, "Zubehör", 50);

        assertEquals(0, service.getLowStockProducts(5).size());
    }

    @Test
    void testGetLowStockProductsFiltered() throws InvalidProductException {
        service.addProduct("PROD-001", "Laptop", 899.99, "Elektronik", 10);
        service.addProduct("PROD-002", "Mouse", 29.99, "Zubehör", 2);
        service.addProduct("PROD-003", "Keyboard", 79.99, "Zubehör", 5);

        var lowStock = service.getLowStockProducts(5);
        assertEquals(2, lowStock.size()); // PROD-002 und PROD-003 sind unter 5
    }

    @Test
    void testGetTotalQuantity() throws InvalidProductException {
        service.addProduct("PROD-001", "Laptop", 899.99, "Elektronik", 10);
        service.addProduct("PROD-002", "Mouse", 29.99, "Zubehör", 50);
        service.addProduct("PROD-003", "Keyboard", 79.99, "Zubehör", 30);

        assertEquals(90, service.getTotalQuantity());
    }

    @Test
    void testGetTotalQuantityEmpty() {
        assertEquals(0, service.getTotalQuantity());
    }

    @Test
    void testGetTotalProductCount() throws InvalidProductException {
        service.addProduct("PROD-001", "Laptop", 899.99, "Elektronik", 10);
        service.addProduct("PROD-002", "Mouse", 29.99, "Zubehör", 50);

        assertEquals(2, service.getTotalProductCount());
    }

    @Test
    void testGetTotalProductCountEmpty() {
        assertEquals(0, service.getTotalProductCount());
    }
}


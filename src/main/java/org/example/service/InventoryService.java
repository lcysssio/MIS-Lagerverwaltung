package org.example.service;

import org.example.exception.InvalidProductException;
import org.example.exception.InsufficientStockException;
import org.example.model.Inventory;
import org.example.model.InventoryItem;
import org.example.model.Product;
import org.example.util.InputValidator;
import java.util.Collection;
import java.util.List;

/**
 * Service-Klasse für die Lagerverwaltungslogik.
 * Implementiert die Business-Logik und kontrolliert den Zugriff auf die Inventory.
 * Diese Klasse fungiert als Vermittler zwischen der UI und dem Datenmodell.
 */
public class InventoryService {

    private final Inventory inventory;

    /**
     * Konstruktor für den InventoryService.
     * @param inventory Die Inventar-Instanz
     */
    public InventoryService(Inventory inventory) {
        this.inventory = inventory;
    }

    // ===== Produkt-Verwaltung =====

    /**
     * Fügt ein neues Produkt zum Lager hinzu.
     * Validiert alle Eingaben vor dem Hinzufügen.
     * @param productId Eindeutige Produkt-ID
     * @param name Produktname
     * @param price Produktpreis
     * @param category Produktkategorie
     * @param initialQuantity Anfängliche Bestandsmenge
     * @throws InvalidProductException Wenn Validierung fehlschlägt oder Produkt existiert
     */
    public void addProduct(String productId, String name, double price,
                          String category, int initialQuantity) throws InvalidProductException {
        // Validierung aller Eingaben
        InputValidator.validateProductId(productId);
        InputValidator.validateProductName(name);
        InputValidator.validatePrice(price);
        InputValidator.validateCategory(category);
        InputValidator.validateQuantity(initialQuantity);

        // Produkt erstellen und hinzufügen
        Product product = new Product(productId, name, price, category);
        inventory.addProduct(product, initialQuantity);
    }

    /**
     * Entfernt ein Produkt aus dem Lager.
     * @param productId Die ID des zu entfernenden Produkts
     * @throws InvalidProductException Wenn das Produkt nicht existiert
     */
    public void removeProduct(String productId) throws InvalidProductException {
        if (productId == null || productId.trim().isEmpty()) {
            throw new InvalidProductException("Produkt-ID darf nicht leer sein!");
        }
        inventory.removeProduct(productId);
    }

    /**
     * Aktualisiert die Informationen eines bestehenden Produkts.
     * @param productId Die ID des Produkts
     * @param name Neuer Produktname (oder null für keine Änderung)
     * @param price Neuer Preis (oder -1 für keine Änderung)
     * @param category Neue Kategorie (oder null für keine Änderung)
     * @throws InvalidProductException Wenn das Produkt nicht existiert oder Validierung fehlschlägt
     */
    public void updateProduct(String productId, String name, double price, String category)
            throws InvalidProductException {
        InventoryItem item = inventory.getProduct(productId);
        if (item == null) {
            throw new InvalidProductException("Produkt mit ID '" + productId + "' nicht gefunden!");
        }

        Product product = item.getProduct();

        // Nur aktualisieren, wenn Werte nicht null/leer sind
        if (name != null && !name.trim().isEmpty()) {
            InputValidator.validateProductName(name);
            product.setName(name);
        }

        if (price >= 0) {
            InputValidator.validatePrice(price);
            product.setPrice(price);
        }

        if (category != null && !category.trim().isEmpty()) {
            InputValidator.validateCategory(category);
            product.setCategory(category);
        }
    }

    // ===== Bestandsverwaltung =====

    /**
     * Erhöht den Bestand eines Produkts.
     * @param productId Die Produkt-ID
     * @param quantity Die hinzuzufügende Menge
     * @throws InvalidProductException Wenn das Produkt nicht existiert oder Validierung fehlschlägt
     */
    public void addStock(String productId, int quantity) throws InvalidProductException {
        if (quantity <= 0) {
            throw new InvalidProductException("Bestandsmenge muss positiv sein!");
        }

        InventoryItem item = inventory.getProduct(productId);
        if (item == null) {
            throw new InvalidProductException("Produkt mit ID '" + productId + "' nicht gefunden!");
        }

        InputValidator.validateQuantity(item.getQuantity() + quantity);
        item.increaseQuantity(quantity);
    }

    /**
     * Reduziert den Bestand eines Produkts.
     * @param productId Die Produkt-ID
     * @param quantity Die zu reduzierende Menge
     * @throws InvalidProductException Wenn das Produkt nicht existiert oder Validierung fehlschlägt
     * @throws InsufficientStockException Wenn nicht genug Bestand vorhanden ist
     */
    public void removeStock(String productId, int quantity)
            throws InvalidProductException, InsufficientStockException {
        if (quantity <= 0) {
            throw new InvalidProductException("Bestandsmenge muss positiv sein!");
        }

        InventoryItem item = inventory.getProduct(productId);
        if (item == null) {
            throw new InvalidProductException("Produkt mit ID '" + productId + "' nicht gefunden!");
        }

        if (!item.decreaseQuantity(quantity)) {
            throw new InsufficientStockException("Nicht genug Bestand! " +
                    "Verfügbar: " + item.getQuantity() + ", Angefordert: " + quantity);
        }
    }

    /**
     * Setzt den Bestand eines Produkts auf einen neuen Wert.
     * @param productId Die Produkt-ID
     * @param quantity Der neue Bestandswert
     * @throws InvalidProductException Wenn das Produkt nicht existiert oder Validierung fehlschlägt
     */
    public void setStock(String productId, int quantity) throws InvalidProductException {
        InventoryItem item = inventory.getProduct(productId);
        if (item == null) {
            throw new InvalidProductException("Produkt mit ID '" + productId + "' nicht gefunden!");
        }

        InputValidator.validateQuantity(quantity);
        item.setQuantity(quantity);
    }

    // ===== Abfragen =====

    /**
     * Gibt ein Produkt nach seiner ID zurück.
     * @param productId Die Produkt-ID
     * @return Das InventoryItem oder null
     */
    public InventoryItem getProduct(String productId) {
        return inventory.getProduct(productId);
    }

    /**
     * Gibt alle Produkte im Lager zurück.
     * @return Alle InventoryItems
     */
    public Collection<InventoryItem> getAllProducts() {
        return inventory.getAllProducts();
    }

    /**
     * Gibt alle Produkte mit niedrigem Bestand zurück.
     * @param threshold Der Schwellwert
     * @return Liste der Produkte mit niedrigem Bestand
     * @throws InvalidProductException Wenn der Schwellwert ungültig ist
     */
    public List<InventoryItem> getLowStockProducts(int threshold) throws InvalidProductException {
        InputValidator.validateThreshold(threshold);
        return inventory.getLowStockProducts(threshold);
    }

    /**
     * Gibt die Gesamtzahl aller Artikel im Lager zurück.
     * @return Gesamtzahl
     */
    public int getTotalQuantity() {
        return inventory.getTotalQuantity();
    }

    /**
     * Gibt die Gesamtzahl der verschiedenen Produkte zurück.
     * @return Anzahl der verschiedenen Produkte
     */
    public int getTotalProductCount() {
        return inventory.size();
    }
}


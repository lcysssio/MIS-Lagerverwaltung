package org.example.model;

import org.example.exception.InvalidProductException;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Klasse zur Verwaltung des gesamten Lagers.
 * Speichert InventoryItems in einer HashMap und bietet CRUD-Operationen.
 */
public class Inventory {

    private final Map<String, InventoryItem> items;

    /**
     * Konstruktor für ein leeres Lager.
     */
    public Inventory() {
        this.items = new HashMap<>();
    }

    // ===== CRUD-Operationen =====

    /**
     * Fügt ein neues Produkt zum Lager hinzu.
     * @param product Das hinzuzufügende Produkt
     * @param initialQuantity Die anfängliche Lagermenge
     * @throws InvalidProductException Wenn das Produkt bereits existiert
     */
    public void addProduct(Product product, int initialQuantity) throws InvalidProductException {
        if (product == null) {
            throw new InvalidProductException("Produkt darf nicht null sein!");
        }

        if (items.containsKey(product.getProductId())) {
            throw new InvalidProductException("Produkt mit ID '" + product.getProductId() +
                    "' existiert bereits!");
        }

        InventoryItem item = new InventoryItem(product, initialQuantity);
        items.put(product.getProductId(), item);
    }

    /**
     * Entfernt ein Produkt aus dem Lager.
     * @param productId Die ID des zu entfernenden Produkts
     * @throws InvalidProductException Wenn das Produkt nicht existiert
     */
    public void removeProduct(String productId) throws InvalidProductException {
        if (!items.containsKey(productId)) {
            throw new InvalidProductException("Produkt mit ID '" + productId +
                    "' existiert nicht!");
        }
        items.remove(productId);
    }

    /**
     * Gibt ein Produkt nach seiner ID zurück.
     * @param productId Die Produkt-ID
     * @return Das InventoryItem oder null, wenn nicht gefunden
     */
    public InventoryItem getProduct(String productId) {
        return items.get(productId);
    }

    /**
     * Gibt alle Produkte im Lager zurück.
     * @return Collection aller InventoryItems
     */
    public Collection<InventoryItem> getAllProducts() {
        return new ArrayList<>(items.values());
    }

    /**
     * Prüft, ob ein Produkt im Lager existiert.
     * @param productId Die Produkt-ID
     * @return true, wenn das Produkt existiert
     */
    public boolean contains(String productId) {
        return items.containsKey(productId);
    }

    /**
     * Gibt die Anzahl der Produkte im Lager zurück.
     * @return Anzahl der Produkte
     */
    public int size() {
        return items.size();
    }

    // ===== Abfragen =====

    /**
     * Gibt alle Produkte mit niedrigem Bestand zurück.
     * @param threshold Der Schwellwert
     * @return Liste der Produkte mit niedrigem Bestand
     */
    public List<InventoryItem> getLowStockProducts(int threshold) {
        return items.values().stream()
                .filter(item -> item.isLowStock(threshold))
                .collect(Collectors.toList());
    }

    /**
     * Gibt die Gesamtanzahl aller Artikel im Lager zurück.
     * @return Gesamtzahl aller Artikel
     */
    public int getTotalQuantity() {
        return items.values().stream()
                .mapToInt(InventoryItem::getQuantity)
                .sum();
    }

    /**
     * Leert das Lager komplett.
     */
    public void clear() {
        items.clear();
    }
}


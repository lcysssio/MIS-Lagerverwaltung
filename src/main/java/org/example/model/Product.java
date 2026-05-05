package org.example.model;

import java.util.Objects;

/**
 * Klasse zur Verwaltung von Produkten im Lager.
 * Enthält grundlegende Produktinformationen wie ID, Name, Preis und Kategorie.
 */
public class Product {

    private final String productId;
    private String name;
    private double price;
    private String category;

    /**
     * Konstruktor für ein neues Produkt.
     * @param productId Eindeutige Kennung des Produkts
     * @param name Name des Produkts
     * @param price Preis des Produkts
     * @param category Kategorie des Produkts
     */
    public Product(String productId, String name, double price, String category) {
        this.productId = productId;
        this.name = name;
        this.price = price;
        this.category = category;
    }

    // ===== Getter =====

    /**
     * Gibt die Produkt-ID zurück.
     * @return Produkt-ID
     */
    public String getProductId() {
        return productId;
    }

    /**
     * Gibt den Produktnamen zurück.
     * @return Produktname
     */
    public String getName() {
        return name;
    }

    /**
     * Gibt den Produktpreis zurück.
     * @return Preis
     */
    public double getPrice() {
        return price;
    }

    /**
     * Gibt die Produktkategorie zurück.
     * @return Kategorie
     */
    public String getCategory() {
        return category;
    }

    // ===== Setter =====

    /**
     * Setzt den Produktnamen.
     * @param name Neuer Produktname
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Setzt den Produktpreis.
     * @param price Neuer Produktpreis
     */
    public void setPrice(double price) {
        this.price = price;
    }

    /**
     * Setzt die Produktkategorie.
     * @param category Neue Produktkategorie
     */
    public void setCategory(String category) {
        this.category = category;
    }

    // ===== Object Methods =====

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return Objects.equals(productId, product.productId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(productId);
    }

    @Override
    public String toString() {
        return "Produkt{" +
                "ID='" + productId + '\'' +
                ", Name='" + name + '\'' +
                ", Preis=" + String.format("%.2f", price) +
                ", Kategorie='" + category + '\'' +
                '}';
    }
}


package org.example.exception;

/**
 * Exception für Bestandsmanagement-Fehler.
 * Wird geworfen, wenn Bestandsoperationen fehlschlagen.
 */
public class InsufficientStockException extends InventoryException {

    /**
     * Konstruktor mit Fehlermeldung.
     * @param message Beschreibung des Bestandsproblems
     */
    public InsufficientStockException(String message) {
        super(message);
    }
}


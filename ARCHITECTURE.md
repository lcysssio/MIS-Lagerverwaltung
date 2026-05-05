# Architektur & Design-Dokumentation

## I. Überblick

Das Lagerverwaltungssystem (MIS) ist nach dem **Model-View-Service (MVS)** Architektur-Pattern aufgebaut, einem vereinfachten Derivat des klassischen MVC-Patterns.

Diese Architektur sorgt für:
- **Klare Separation of Concerns**: Jede Schicht hat eine **spezifische Verantwortung**
- **Wartbarkeit**: Änderungen können isoliert vorgenommen werden
- **Testbarkeit**: Jede Komponente kann unabhängig getestet werden
- **Wiederverwendbarkeit**: Der Service-Layer kann von verschiedenen Interfaces aus genutzt werden

---

## II. Architektur-Schichten

### Schicht 1: Model Layer (Datenmodelle)
**Dateien**: `Product.java`, `InventoryItem.java`, `Inventory.java`

**Verantwortung**:
- Definition von Datenstrukturen
- Verwaltung des Lagerspeichers (HashMap-basiert)
- Basis-CRUD Operationen ohne Geschäftslogik

**Klassenübersicht**:

```
┌─────────────────────────────────┐
│       Product                   │
├─────────────────────────────────┤
│ - productId: String             │
│ - name: String                  │
│ - price: double                 │
│ - category: String              │
│                                 │
│ + getName(): String             │
│ + getPrice(): double            │
│ + equals(o): boolean            │
│ + hashCode(): int               │
└─────────────────────────────────┘

┌──────────────────────────────────┐
│     InventoryItem                │
├──────────────────────────────────┤
│ - product: Product               │
│ - quantity: int                  │
│                                  │
│ + getProduct(): Product          │
│ + increaseQuantity(int): void    │
│ + decreaseQuantity(int): boolean │
│ + isLowStock(int): boolean       │
└──────────────────────────────────┘

┌────────────────────────────────────────┐
│    Inventory                           │
├────────────────────────────────────────┤
│ - items: Map<String, InventoryItem>    │
│                                        │
│ + addProduct(Product, int): void       │
│ + removeProduct(String): void          │
│ + getProduct(String): InventoryItem    │
│ + getLowStockProducts(int): List       │
└────────────────────────────────────────┘
```

---

### Schicht 2: Service Layer (Geschäftslogik)
**Datei**: `InventoryService.java`

**Verantwortung**:
- Implementierung der Business-Logik
- Validierung aller Eingaben
- Orchestrierung komplexer Operationen
- Exception-Handling und Fehlerbehandlung

**Wichtige Methoden**:
```java
// Produkt-Verwaltung
addProduct(String id, String name, double price, String category, int qty)
removeProduct(String productId)
updateProduct(String id, String name, double price, String category)

// Bestandsverwaltung
addStock(String productId, int quantity)
removeStock(String productId, int quantity)
setStock(String productId, int quantity)

// Abfragen
getProduct(String productId)
getAllProducts()
getLowStockProducts(int threshold)
getTotalQuantity()
getTotalProductCount()
```

**Validierungsprozess**:
1. Input-Länge prüfen (max. Zeichenlimits)
2. Format validieren (nur alphanumerisch für IDs)
3. Wertbereiche prüfen (Preis > 0, Menge >= 0)
4. Duplikate prüfen (bei Produktanlage)
5. Existenzprüfung (bei Modifikation)

---

### Schicht 3: View Layer (Benutzerinteraktion)
**Dateien**: `MenuController.java`, `IOHandler.java`

**Verantwortung**:
- Benutzer-Interface und Menü-Navigation
- Ein/Ausgabe-Handling
- Benutzer-Feedback (Erfolg/Fehler-Meldungen)

**Menü-Hierarchie**:
```
Hauptmenü
├── 1. Produktverwaltung
│   ├── Neues Produkt hinzufügen
│   ├── Produkt aktualisieren
│   ├── Produkt löschen
│   ├── Alle Produkte anzeigen
│   └── Zurück
├── 2. Bestandsabfragen
│   ├── Alle Produkte anzeigen
│   ├── Nach ID suchen
│   ├── Niedrige Bestände
│   ├── Statistiken
│   └── Zurück
├── 3. Bestandsaktualisierung
│   ├── Bestand erhöhen
│   ├── Bestand reduzieren
│   ├── Bestand auf Wert setzen
│   └── Zurück
└── 4. Programm beenden
```

---

## III. Exception-Hierarchie

```
                    Exception
                        ↓
            InventoryException (Basis)
                    ↓
        ┌───────────┴────────────┐
        ↓                        ↓
InvalidProductException   InsufficientStockException
(Validierungsfehler)      (Bestandsmangel)
```

**Exception-Verwendung**:
- `InventoryException`: Basis-Exception für alle Lager-Fehler
- `InvalidProductException`: Bei ungültigen Produktdaten oder Produkt existiert nicht
- `InsufficientStockException`: Wenn Bestand nicht ausreichend für Entnahme ist

---

## IV. Datenfluss Beispiel: Bestandserhöhung

```
Benutzer gibt "Bestand erhöhen" ein
            ↓
      MenuController.increaseStock()
            ↓
      User gibt Produkt-ID und Menge ein
            ↓
      InventoryService.addStock(productId, quantity)
            ↓
      InputValidator.validateQuantity()
            ↓
      Inventory.getProduct(productId)
            ↓
      InventoryItem.increaseQuantity(quantity)
            ↓
      IOHandler.printSuccess("Bestand wurde erhöht!")
```

---

## V. Validierungskette

```
InputValidator
├── validateProductId(String)
│   └── Länge <= 50, nur [a-zA-Z0-9_-]
│
├── validateProductName(String)
│   └── Nicht leer, Länge <= 100
│
├── validatePrice(double)
│   └── 0 <= price <= 1000000
│
├── validateQuantity(int)
│   └── 0 <= quantity <= 999999
│
├── validateCategory(String)
│   └── Nicht leer, Länge <= 100
│
└── validateThreshold(int)
    └── threshold >= 0
```

---

## VI. Design-Patterns

### 1. Service Locator Pattern
Der `InventoryService` lokalisiert die `Inventory` und bietet ein einheitliches Interface zur Geschäftslogik.

### 2. Factory Pattern
Neue Produkte und Inventarelemente werden zentral erstellt (im Service/Model).

### 3. Singleton Pattern (Implicit)
Eine einzelne `Inventory` Instanz ist der Single Source of Truth für Lägerdaten.

### 4. Strategy Pattern
Verschiedene Validierungsstrategien in `InputValidator` für verschiedene Datentypen.

### 5. Command Pattern
Jede Menü-Option entspricht einem Command (addProduct, removeStock, etc.)

---

## VII. Erwerbsmöglichkeiten

### 7.1 Datenpersistierung

**Aktuelles System**: In-Memory (HashMap)

**Mögliche Erweiterungen**:

```java
// Repository Pattern Introduction
public interface InventoryRepository {
    void save(Inventory inventory);
    Inventory load();
}

public class FileSystemRepository implements InventoryRepository {
    // CSV/JSON Datei-basierte Persistierung
}

public class DatabaseRepository implements InventoryRepository {
    // SQL/NoSQL Datenbankanbindung
}
```

### 7.2 Audit Logging

```java
public class AuditLog {
    private LocalDateTime timestamp;
    private String action;
    private String productId;
    private int quantity;
    // ...
}
```

### 7.3 Multi-Warehouse Support

```java
public class Warehouse {
    private String warehouseId;
    private Inventory inventory;
}
```

### 7.4 REST API / Web-Service

Migrieren Sie den Service mit einem Web-Framework (Spring Boot):
```java
@RestController
@RequestMapping("/api/inventory")
public class InventoryController {
    @GetMapping("/products")
    public List<InventoryItem> getAllProducts() { ... }
    
    @PostMapping("/products")
    public void addProduct(@RequestBody Product product) { ... }
}
```

---

## VIII. Best Practices implementiert

✅ **Immutability**: ProductId ist final  
✅ **Null Safety**: Null-Checks vor Verwendung  
✅ **Input Validation**: Zentrale Validierung in Validator-Klasse  
✅ **Exception Handling**: Spezialisierte Exceptions  
✅ **Documentation**: JavaDoc Kommentare in allen Klassen  
✅ **DRY Principle**: Keine Code-Duplikation  
✅ **SOLID Principles**:
  - Single Responsibility: Jede Klasse hat eine Aufgabe
  - Open/Closed: Erweiterbar durch neue Services/Exceptions
  - Liskov Substitution: Exception-Hierarchie
  - Interface Segregation: Kleine, fokussierte Interfaces
  - Dependency Inversion: Service hängt von Abstraktion (Inventory) ab

---

## IX. Testing-Strategie

### Unit Tests

```java
// ProductTest.java
@Test
void testProductEquality() { ... }

@Test
void testProductToString() { ... }

// InventoryServiceTest.java
@Test
void testAddProductSuccess() { ... }

@Test
void testAddProductDuplicate() { ... }

@Test
void testRemoveStockInsufficientQuantity() { ... }

// InputValidatorTest.java
@Test
void testValidateProductIdSuccess() { ... }

@Test
void testValidateProductIdEmpty() { ... }
```

### Integration Tests

- Test der vollständigen Benutzerinteraktion
- Test aller Menü-Pfade
- Test der Fehlerbehandlung

---

## X. Performance-Überlegungen

- **Zeit-Komplexität**: O(1) für Produkt-Abfragen (HashMap)
- **Platz-Komplexität**: O(n) wobei n die Anzahl der Produkte
- **Skalierbarkeit**: Gut für bis zu ~100.000 Produkte im In-Memory Speicher

---

## XI. Sicherheits-Überlegungen

1. **Input-Verzöberung**: Alle Inputs werden trimmed und validiert
2. **Größ Limits**: Name/ID/Kategorie haben maximale Längen
3. **Numerische Grenzen**: Preis und Menge haben min/max Werte
4. **No SQL Injection**: Nicht anwendbar (keine Datenbank)
5. **Error Messages**: Informativ ohne sensitive Daten preiszugeben

---

**Dokument-Version**: 1.0  
**Letztes Update**: Mai 2026


# Lagerverwaltungssystem (MIS)

## Projektübersicht

Das **Lagerverwaltungssystem (Inventory Management System, MIS)** ist eine objektorientierte Konsolenanwendung zur Verwaltung von Waren im Lager. Das System ermöglicht die Verwaltung von Produkten, deren Bestandsmengen und bietet umfangreiche Abfragefunktionen.

Das Projekt demonstriert die Anwendung von klassischen Softwareentwicklungskonzepten und Patterns in einer stabilen Architektur mit klarer Fehlerbehandlung.

---

## Funktionsumfang

### 1. Produktverwaltung
- ✅ **Neues Produkt hinzufügen**: Produkte mit ID, Name, Preis und Kategorie anlegen
- ✅ **Produkt aktualisieren**: Existierende Produkte bearbeiten
- ✅ **Produkt löschen**: Produkte aus dem Lager entfernen
- ✅ **Alle Produkte anzeigen**: Übersicht aller Produkte mit Details

### 2. Bestandsverwaltung
- ✅ **Bestand abfragen**: Aktuelle Bestände einsehen
- ✅ **Bestand erhöhen**: Wareneingang buchen
- ✅ **Bestand reduzieren**: Warenausgang buchen mit Verfügbarkeitsprüfung
- ✅ **Bestand auf Wert setzen**: Inventurdifferenzen korrigieren

### 3. Bestandsabfragen
- ✅ **Nach ID suchen**: Schnelle Produktsuche
- ✅ **Produkte mit niedrigem Bestand**: Warnsystem für kritische Bestände
- ✅ **Lager-Statistiken**: Gesamtübersicht und Statistiken

### 4. Fehlerbehandlung
- ✅ **Input-Validierung**: Schutz vor ungültigen Eingaben
- ✅ **Fehlerresistente Eingaben**: Kein Absturz bei fehlerhaften Daten
- ✅ **Benutzerfreundliche Fehlermeldungen**: Klare Beschreibung von Problemen
- ✅ **Exception-Handling**: Spezialisierte Exceptions für verschiedene Fehlertypen

---

## Systemanforderungen

- **Java**: JDK 11 oder höher (getestet mit JDK 25)
- **Build-Tool**: Gradle (mit Gradle Wrapper enthalten)
- **Betriebssystem**: macOS, Linux oder Windows

---

## Installation & Ausführung

### 1. Projekt klonen/entpacken
```bash
cd /Users/hennes/Documents/Inteliji/MIS
```

### 2. Projekt bauen
```bash
./gradlew build
```

### 3. Anwendung starten
```bash
./gradlew run
```

---

## Benutzerhandbuch

### Hauptmenü
Nach dem Start wird das Hauptmenü angezeigt:
```
=====================================
=== LAGERVERWALTUNGS-SYSTEM ===
=====================================
1. Produkt verwalten
2. Bestand abfragen
3. Bestand aktualisieren
4. Programm beenden
=====================================
```

### 1. Produktverwaltung (Menü 1)
Ermöglicht das Hinzufügen, Aktualisieren und Löschen von Produkten.

**Beispiel - Neues Produkt hinzufügen:**
```
--- Neues Produkt hinzufügen ---
Produkt-ID: PROD-001
Produktname: Laptop
Preis: 899.99
Kategorie: Elektronik
Anfängliche Bestandsmenge: 10
✅ ERFOLG: Produkt 'Laptop' wurde erfolgreich hinzugefügt!
```

### 2. Bestandsabfragen (Menü 2)
Anzeige von Produkten und deren Bestandsinformationen.

**Optionen:**
- Alle Produkte anzeigen
- Produkt nach ID suchen
- Produkte mit niedrigem Bestand
- Lager-Statistiken

### 3. Bestandsaktualisierung (Menü 3)
Verwaltung von Bestandsbewegungen.

**Beispiel - Bestand erhöhen:**
```
--- Bestand erhöhen ---
Produkt-ID: PROD-001
Menge zu erhöhen: 5
✅ ERFOLG: Bestand wurde erhöht!
```

---

## Technische Architektur

### Package-Struktur
```
org.example/
├── model/
│   ├── Product.java           # Produktdatenmodell
│   ├── InventoryItem.java     # Lagereintrag mit Produkt & Menge
│   └── Inventory.java         # Lagerspeicher und CRUD-Operationen
│
├── service/
│   └── InventoryService.java  # Business-Logik Layer
│
├── view/
│   └── MenuController.java    # Benutzerinteraktions-Controller
│
├── util/
│   ├── InputValidator.java    # Input-Validierungslogik
│   └── IOHandler.java         # Konsolen-Ein/Ausgabe
│
├── exception/
│   ├── InventoryException.java         # Basis-Exception
│   ├── InvalidProductException.java    # Produkt-Validierungsfehler
│   └── InsufficientStockException.java # Bestandsmangel-Fehler
│
└── Main.java                   # Programmeinstiegspunkt
```

### Architektur-Pattern

Das System folgt einer **3-schichtigen Architektur**:

1. **View Layer** (`MenuController`): Benutzerinteraktion und Menü-Navigation
2. **Service Layer** (`InventoryService`): Business-Logik und Validierung
3. **Model Layer** (`Product`, `InventoryItem`, `Inventory`): Datenmodelle und Speicher

```
┌─────────────────────────┐
│   View (MenuController) │  ← Benutzer-Eingabe/Ausgabe
├─────────────────────────┤
│ Service (InventoryService) │ ← Business-Logik & Validierung
├─────────────────────────┤
│  Model (Inventory, etc) │  ← Datenmodelle & Speicher
└─────────────────────────┘
```

### Fehlerbehandlung

Das System verwendet spezialisierte Exceptions:

- **`InventoryException`**: Basis-Exception für alle Lagerfehler
- **`InvalidProductException`**: Fehler bei Produkt-Validierung
- **`InsufficientStockException`**: Unzureichender Bestand

Alle Eingaben werden validiert, bevor sie verarbeitet werden.

---

## Entwicklung & Erweiterbarkeit

### Mögliche Erweiterungen

1. **Datenpersistierung**: Der aktuelle Code verwendet In-Memory Speicher. Erweiterungen könnten sein:
   - CSV/JSON Export/Import
   - Datenbankanbindung (SQL)
   - Datei-basierte Persistierung

2. **Audit-Logging**: Protokollierung aller Bestandsbewegungen mit Zeitstempel

3. **Multi-User Support**: Benutzer-Authentifizierung und Rollen-Management

4. **Grafische Benutzeroberfläche**: Migration vom Konsolen- zu GUI-Interface

5. **REST API**: Anbindung eines Web-Frontends

### Testing

Unit-Tests können mit JUnit 5 erstellt werden:
```bash
./gradlew test
```

---

## Häufig gestellte Fragen

**Q: Werden Daten gespeichert?**
A: Nein, derzeit verwendet das System In-Memory Speicher. Daten gehen beim Programm-Ende verloren. Persistierung kann später hinzugefügt werden.

**Q: Ist das System produktionsreif?**
A: Dieses System ist für Lern- und Demonstrations zwecke konzipiert. Für produktive Nutzung sollten weitere Features wie Datenpersistierung und Authentifizierung hinzugefügt werden.

**Q: Kann ich das System anpassen?**
A: Ja! Der Code ist modular und gut dokumentiert. Sie können neue Features im Service-Layer und View-Layer hinzufügen.

---

## Kontakt & Support

Bei Fragen oder Problemen konsultieren Sie bitte die Dokumentation oder die Inline-Kommentare im Code.

---

**Version**: 1.0-SNAPSHOT  
**Entwickelt mit**: Java, Gradle  
**Lizenz**: MIT


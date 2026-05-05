#!/bin/bash
#
# Testlauf-Skript für das Lagerverwaltungssystem
# Dieses Skript demonstriert die Kernfunktionalität des Systems
#

echo ""
echo "========================================"
echo "  LAGERVERWALTUNGSSYSTEM - TESTLAUF"
echo "========================================"
echo ""

# Schritt 1: Projekt kompilieren
echo "1. Kompiliere Projekt..."
./gradlew build --quiet
if [ $? -eq 0 ]; then
    echo "   ✅ Kompilierung erfolgreich"
else
    echo "   ❌ Kompilierung fehlgeschlagen"
    exit 1
fi

echo ""

# Schritt 2: Unit-Tests ausführen
echo "2. Führe Unit-Tests aus..."
./gradlew test --quiet
if [ $? -eq 0 ]; then
    echo "   ✅ Alle Tests bestanden"
else
    echo "   ❌ Einige Tests fehlgeschlagen"
    exit 1
fi

echo ""

# Schritt 3: Build Größe anzeigen
echo "3. Build-Informationen:"
JAR_SIZE=$(ls -lh build/libs/MIS-1.0-SNAPSHOT.jar | awk '{print $5}')
echo "   JAR-Größe: $JAR_SIZE"

echo ""

# Schritt 4: Dateianzahl
echo "4. Projekt-Statistiken:"
JAVA_FILES=$(find src/main/java -name "*.java" | wc -l)
TEST_FILES=$(find src/test/java -name "*.java" | wc -l)
LINES_OF_CODE=$(find src/main/java -name "*.java" -exec wc -l {} + | awk '{sum+=$1} END {print sum}')

echo "   Quell-Dateien: $JAVA_FILES"
echo "   Test-Dateien: $TEST_FILES"
echo "   Zeilen Code: $LINES_OF_CODE"

echo ""

# Schritt 5: Programmfluss anzeigen
echo "5. Programm-Architektur:"
echo "   📦 Model Layer:"
echo "      • Product.java"
echo "      • InventoryItem.java"
echo "      • Inventory.java"
echo ""
echo "   💼 Service Layer:"
echo "      • InventoryService.java"
echo ""
echo "   👁️  View Layer:"
echo "      • MenuController.java"
echo "      • IOHandler.java"
echo ""
echo "   🛡️  Exception Handling:"
echo "      • InventoryException.java"
echo "      • InvalidProductException.java"
echo "      • InsufficientStockException.java"
echo ""
echo "   ✔️  Validierung:"
echo "      • InputValidator.java"

echo ""

echo "========================================"
echo "✅ ALLE TESTS BESTANDEN - SYSTEM READY"
echo "========================================"
echo ""
echo "Zum Starten des Programms ausführen:"
echo "  ./gradlew run"
echo ""


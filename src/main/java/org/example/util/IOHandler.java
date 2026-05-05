package org.example.util;

import java.util.Scanner;

/**
 * Utility-Klasse für Ein- und Ausgabe auf der Konsole.
 * Kapselt alle Eingabe/Ausgabe-Operationen und stellt sichere Eingabemethoden bereit.
 */
public class IOHandler {

    private static final Scanner scanner = new Scanner(System.in);

    // ===== Ausgabemethoden =====

    /**
     * Gibt eine Nachricht auf der Konsole aus.
     * @param message Die auszugebende Nachricht
     */
    public static void print(String message) {
        System.out.println(message);
    }

    /**
     * Gibt eine Info-Nachricht aus (mit Präfix).
     * @param message Die Nachricht
     */
    public static void printInfo(String message) {
        System.out.println("ℹ️  INFO: " + message);
    }

    /**
     * Gibt eine Fehlermeldung aus (mit Präfix).
     * @param message Die Fehlermeldung
     */
    public static void printError(String message) {
        System.out.println("❌ FEHLER: " + message);
    }

    /**
     * Gibt eine Erfolgsmeldung aus (mit Präfix).
     * @param message Die Erfolgsmeldung
     */
    public static void printSuccess(String message) {
        System.out.println("✅ ERFOLG: " + message);
    }

    /**
     * Gibt eine Trennlinie für bessere Lesbarkeit aus.
     */
    public static void printSeparator() {
        System.out.println("=====================================");
    }

    /**
     * Gibt ein Menü aus.
     * @param title Der Titel des Menüs
     * @param options Die Menüoptionen
     */
    public static void printMenu(String title, String... options) {
        printSeparator();
        System.out.println(title);
        printSeparator();
        for (int i = 0; i < options.length; i++) {
            System.out.println((i + 1) + ". " + options[i]);
        }
        printSeparator();
    }

    // ===== Eingabemethoden =====

    /**
     * Liest einen String von der Eingabe.
     * @param prompt Die Eingaufforderung
     * @return Der eingegebene String (getrimmt)
     */
    public static String readString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    /**
     * Liest eine ganze Zahl von der Eingabe mit Validierung.
     * @param prompt Die Eingaufforderung
     * @return Die eingegebene Integer-Zahl
     */
    public static int readInteger(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String input = scanner.nextLine().trim();
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                printError("Bitte geben Sie eine gültige ganze Zahl ein!");
            }
        }
    }

    /**
     * Liest eine Kommazahl von der Eingabe mit Validierung.
     * @param prompt Die Eingaufforderung
     * @return Die eingegebene Double-Zahl
     */
    public static double readDouble(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String input = scanner.nextLine().trim();
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                printError("Bitte geben Sie eine gültige Dezimalzahl ein!");
            }
        }
    }

    /**
     * Fragt den Benutzer nach einer Ja/Nein-Bestätigung.
     * @param prompt Die Frage
     * @return true für Ja, false für Nein
     */
    public static boolean readConfirmation(String prompt) {
        while (true) {
            String input = readString(prompt + " (j/n): ").toLowerCase();
            if (input.equals("j") || input.equals("ja")) {
                return true;
            } else if (input.equals("n") || input.equals("nein")) {
                return false;
            } else {
                printError("Bitte antworten Sie mit 'j' oder 'n'!");
            }
        }
    }

    /**
     * Gibt eine Pausenmeldung aus und wartet auf eine Eingabe.
     */
    public static void pause() {
        System.out.print("Drücken Sie ENTER um fortzufahren...");
        scanner.nextLine();
    }
}


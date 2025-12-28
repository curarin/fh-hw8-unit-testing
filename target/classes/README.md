Hausübung 8: Kundenverwaltung- Schreiben von Unit-Tests

# Einleitung

Du erhältst einen bestehenden Source-Code für die Verwaltung von Kunden, welcher aus 2 Klassen besteht. Deine Aufgabe ist es, umfangreiche Unit-Tests zu schreiben, um die Funktionalität der Klasse sicherzustellen. Dabei sollst du Standardfälle, Sonderfälle und Randfälle (Edge-Cases) abdecken.

# Aufgabenstellung

## Schreibe Unit-Tests

Schreibe umfangreiche Unit-Tests für die Klassen Kunde und Kundenverwaltung, um die Funktionen und möglichen Randfälle abzudecken.

## Testfälle, die du abdecken musst

- Normale Nutzung:
    - Füge gültige Kunden hinzu und überprüfe, ob sie in der Liste erscheinen.
    - Entferne einen Kunden per ID und überprüfe, ob die Liste korrekt aktualisiert wurde.
    - Hole einen Kunden per ID und verifiziere die zurückgegebenen Werte.
    - Erhalte die Gesamtanzahl der Kunden.
- Fehlerhafte Eingaben:
    - Versuche, einen Kunden mit leerem Namen hinzuzufügen.
    - Füge einen Kunden mit einer ungültigen E-Mail-Adresse hinzu (z. B. ohne „@").
    - Entferne einen Kunden mit einer nicht existierenden ID.
    - Hole einen Kunden mit einer ungültigen ID.
- Edge-Cases:
    - Teste das Verhalten bei einer leeren Kundenliste.
    - Füge Kunden mit hohen ID-Werten hinzu und überprüfe die Konsistenz.
    - Füge Kunden mit Sonderzeichen im Namen hinzu.
    - Teste das Verhalten bei doppelten IDs (Kunden mit derselben ID hinzufügen).
- Integrationstests:
    - Füge Kunden hinzu, entferne sie und überprüfe die Auswirkungen auf die Gesamtanzahl.
    - Füge mehrere Kunden hinzu und überprüfe, ob alle korrekt abrufbar sind.

## Zusätzliche Anforderungen

- Verwende org.junit.jupiter und Assertions wie assertEquals, assertThrows, assertTrue, assertFalse und assertNotNull.
- Wähle aussagekräftige Namen für deine Testmethoden.

Es müssen mindestens 15 sinnvolle, der Aufgabenstellung entsprechende, Unit-Tests erstellt werden und alle Funktionen im bestehenden Source-Code durch Unit-Tests abgedeckt werden.
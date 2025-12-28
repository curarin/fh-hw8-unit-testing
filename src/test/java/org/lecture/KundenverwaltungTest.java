package org.lecture;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class KundenverwaltungTest {

     /*
    Folgende Tests mind. benötigt für Kunden Klasse:
    - Kunde per ID holen & Werte verifizieren
    - Kunde mit nicht existierender ID entfernen
    - Kunde mit ungültiger ID holen
    - Verhalten bei doppelten IDs überprüfen
     */

    @Test
    public void testKundePerIdHolenHappyPath() {
        Kundenverwaltung kv = new Kundenverwaltung();
        kv.kundeHinzufuegen(new Kunde(1, "Test1", "test@mail.com"));
        Kunde kunde1 = kv.kundeMitId(1);

        assertNotNull(kunde1);
        assertEquals(1, kunde1.getId());
        assertEquals("Test1", kunde1.getName());
        assertEquals("test@mail.com", kunde1.getEmail());
    }

    @Test
    public void testKundePerUngueltigerIdholen() {
        Kundenverwaltung kv = new Kundenverwaltung();
        assertNull(kv.kundeMitId(2));
    }

    @Test
    public void testKundeMitNichtExistierenderIdEntfernen() {
        Kundenverwaltung kv = new Kundenverwaltung();
        assertNull(kv.kundeEntfernen(1));
    }

    @Test
    public void testKundeWirdDoppeltHinzugefuegt() {
        Kundenverwaltung kv = new Kundenverwaltung();
        Kunde kunde1 = new Kunde(1, "Kunde1", "kunde@mail.com");

        kv.kundeHinzufuegen(kunde1);
        kv.kundeHinzufuegen(kunde1);

        // Wenn ein Kunde doppelt hinzugefügt wird, soll er auch doppelt vorhanden sein
        assertEquals(2, kv.alleKunden().size());
    }

    @Test
    public void testKundenMitIdenterIdWerdenHinzugefuegt() {
        Kundenverwaltung kv = new Kundenverwaltung();
        Kunde kunde1 = new Kunde(1, "Kunde1", "kunde1@mail.com");
        Kunde kunde2 = new Kunde(1, "Kunde2", "kunde2@mail.com");

        kv.kundeHinzufuegen(kunde1);
        assertEquals(1, kv.alleKunden().size());

        kv.kundeHinzufuegen(kunde2);
        assertEquals(2, kv.alleKunden().size());
    }

    @Test
    public void testNurDerErsteHinzugefugteKundeWirdBeiDopplungenRetourniert() {
        // Hier testen wir, ob bei doppelten ID Einträgen der erste hinzugefügte Kunde retourniert wurde
        Kundenverwaltung kv = new Kundenverwaltung();
        Kunde kunde1 = new Kunde(1, "Kunde1", "kunde1@mail.com");
        Kunde kunde2 = new Kunde(1, "Kunde2", "kunde2@mail.com");
        kv.kundeHinzufuegen(kunde1);
        kv.kundeHinzufuegen(kunde2);

        assertEquals("Kunde1", kv.kundeMitId(1).getName());

    }
}

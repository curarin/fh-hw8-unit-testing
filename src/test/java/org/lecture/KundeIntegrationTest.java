package org.lecture;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;


public class KundeIntegrationTest {

    @Test
    public void testGesamtanzahlVerhaltenAendertSich() {
        Kundenverwaltung kv = new Kundenverwaltung();

        // Wir fügen Kunden hinzu und erwarten dass die Liste wächst
        kv.kundeHinzufuegen(new Kunde(1, "Test1", "test@mail.com"));
        assertEquals(1, kv.alleKunden().size());

        kv.kundeHinzufuegen(new Kunde(2, "Kunde2", "test@mail.com"));
        assertEquals(2, kv.alleKunden().size());

        kv.kundeHinzufuegen(new Kunde(3, "Kunde3", "test@mail.com"));
        assertEquals(3, kv.alleKunden().size());

        // Wir entfernen den ersten Kunden per ID und erwarten, dass die Liste um 1 geschrumpft ist
        kv.kundeEntfernen(3);
        assertEquals(2, kv.alleKunden().size());

        kv.kundeEntfernen(1);
        assertEquals(1, kv.alleKunden().size());

        // Wir nehmen Kunden IDs 1 & 3 weg und erwarten, dass 2 noch da ist
        assertNotNull(kv.kundeMitId(2));
    }

    @Test
    public void testAlleKundenLassenSichKorrektAbrufen() {
        Kundenverwaltung kv = new Kundenverwaltung();

        for (int i = 0; i < 100; i++) {
            kv.kundeHinzufuegen(new Kunde(i, "Kunde" + i, i + "@mail.com"));
        }

        for (Kunde kunde : kv.alleKunden()) {
            assertNotNull(kunde);
        }

    }
}

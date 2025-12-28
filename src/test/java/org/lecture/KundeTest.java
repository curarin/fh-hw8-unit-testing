package org.lecture;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class KundeTest {

    /*
    Folgende Tests mind. benötigt für Kunden Klasse:
    - Kunde mit leerem Namen hinzufügen
    - Kunde mit ungültiger Email hinzufügen
    - Kunde mit hohen ID Werten hinzufügen und Konsistenz überprüfen
    - Kunden mit Sonderzeichen im Namen hinzufügen
    - Kunden mit identer ID
     */

    @Test
    public void testHappyPathKunde() {
        Kunde kunde = new Kunde(123, "Test", "email@email.com");
        assertEquals(123, kunde.getId());
        assertEquals("Test", kunde.getName());
        assertEquals("email@email.com", kunde.getEmail());
    }

    @Test
    public void testKundeMitLeeremNamen() {
        assertThrows(IllegalArgumentException.class, () -> new Kunde(1, "", "test@test.com"));
    }

    @Test
    public void testKundeMitUngueltigerEmail() {
        assertThrows(IllegalArgumentException.class, () -> new Kunde(1, "Test", "keinemail.com"));
    }

    @Test
    public void testKundeMitHohenIds() {
        Kunde kunde1 = new Kunde(65000, "Test1", "test1@mail.com");
        Kunde kunde2 = new Kunde(700000, "Test2", "test2@mail.com");
        Kunde kunde3 = new Kunde(7000000, "Test3", "test3@mail.com");
        // Max Int Value für 32Bit
        Kunde kunde4 = new Kunde(2147483647, "Test4", "test4@mail.com");

        assertEquals(65000, kunde1.getId());
        assertEquals("Test1", kunde1.getName());
        assertEquals("test1@mail.com",  kunde1.getEmail());

        assertEquals(700000, kunde2.getId());
        assertEquals("Test2", kunde2.getName());
        assertEquals("test2@mail.com", kunde2.getEmail());

        assertEquals(7000000, kunde3.getId());
        assertEquals("Test3", kunde3.getName());
        assertEquals("test3@mail.com", kunde3.getEmail());

        assertEquals(2147483647, kunde4.getId());
        assertEquals("Test4", kunde4.getName());
        assertEquals("test4@mail.com", kunde4.getEmail());
    }

    @Test
    public void testKundeMitSonderzeichenImNamen() {
        // UTF 8 Sonderzeichen
        Kunde kunde1 = new Kunde(1, "test©", "test1@mail.com");
        Kunde kunde2 = new Kunde(2, "Àtest", "test2@mail.com");
        Kunde kunde3 = new Kunde(3, "teñst", "test3@mail.com");

        assertEquals("test©", kunde1.getName());
        assertEquals("Àtest", kunde2.getName());
        assertEquals("teñst", kunde3.getName());
    }

    @Test
    public void testKundeMitNullName() {
        assertThrows(IllegalArgumentException.class, () -> new Kunde(1, null, "test@mail.com"));
    }

    @Test
    public void testKundeMitNullEmail() {
        assertThrows(IllegalArgumentException.class, () -> new Kunde(1, "Test1", null));
    }

    @Test
    public void testKundeMitIdenterId() {
        // Expected: Kunde darf angelegt werden, selbst wenn die ID bereits vergeben wurde
         Kunde kunde1 = new Kunde(1, "Kunde1", "kunde1@mail.com");
         Kunde kunde2 = new Kunde(1, "Kunde2", "kunde2@mail.com");

         assertNotNull(kunde1);
         assertNotNull(kunde2);
    }
}

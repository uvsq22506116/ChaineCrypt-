package fr.uvsq.cprog.mvnjunit;


import org.junit.Test;
import static org.junit.Assert.*;

public class ChaineCrypteeTest {
    
     @Test(expected = IllegalArgumentException.class)
    public void testTexteNull() {
        ChaineCryptee.deEnClair(null, 3); // doit lancer IllegalArgumentException
    }
    // Cas 1 : chiffrement simple
    @Test
    public void testChiffrementSimple() {
        ChaineCryptee c = ChaineCryptee.deEnClair("ABC", 3);
        assertEquals("DEF", c.crypte());
    }

    // Cas 2 : déchiffrement simple
    @Test
    public void testDechiffrementSimple() {
        ChaineCryptee c = ChaineCryptee.deCryptee("DEF", 3);
        assertEquals("ABC", c.decrypte());
    }

    // Cas 3 : gestion des espaces
    @Test
    public void testAvecEspace() {
        ChaineCryptee c = ChaineCryptee.deEnClair("A B C", 2);
        assertEquals("C D E", c.crypte());
        assertEquals("A B C", c.decrypte());
    }

    // Cas 4 : décalage > 26
    @Test
    public void testDecalageSuperieurA26() {
        ChaineCryptee c = ChaineCryptee.deEnClair("XYZ", 27); // équivaut à 1
        assertEquals("YZA", c.crypte());
        assertEquals("XYZ", c.decrypte());
    }

    // Cas 5 : décalage nul
    @Test
    public void testDecalageNul() {
        ChaineCryptee c = ChaineCryptee.deEnClair("HELLO", 0);
        assertEquals("HELLO", c.crypte());
        assertEquals("HELLO", c.decrypte());
    }

    // Cas 6 : chaîne vide
    @Test
    public void testChaineVide() {
        ChaineCryptee c = ChaineCryptee.deEnClair("", 5);
        assertEquals("", c.crypte());
        assertEquals("", c.decrypte());
    }

    // Cas 7 : chaîne null → exception
    @Test(expected = IllegalArgumentException.class)
    public void testChaineNull() {
        ChaineCryptee.deEnClair(null, 3);
    }

    // Cas 8 : caractères invalides → exception
    @Test(expected = IllegalArgumentException.class)
    public void testCaractereInvalide() {
        ChaineCryptee.deEnClair("HELLO!", 3);
    }

    // Cas 9 : décalage négatif
    @Test
    public void testDecalageNegatif() {
        ChaineCryptee c = ChaineCryptee.deEnClair("BCD", -1); // équivaut à 25
        assertEquals("ABC", c.crypte());
        assertEquals("BCD", c.decrypte());
    }
}

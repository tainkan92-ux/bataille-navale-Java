import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.Scanner;

public class BatailleNavaleMethodeTest {

    @Test
    void peutPlacer() {


        //  plateau vide
        char[][] plateauVideH = new char[10][10];
        MethodesBatailleNavale.remplitLePLateauVide(plateauVideH);
        assertTrue(MethodesBatailleNavale.peutPlacer(plateauVideH, 0, 0, 5, 'H'), "cas plateau vide horizontal");

        char[][] plateauVideV = new char[10][10];
        MethodesBatailleNavale.remplitLePLateauVide(plateauVideV);
        assertTrue(MethodesBatailleNavale.peutPlacer(plateauVideV, 0, 0, 5, 'V'), "cas plateau vide vertical");

        //  bateau aux bornes du plateau

        char[][] plateauBordDroite = new char[10][10];
        MethodesBatailleNavale.remplitLePLateauVide(plateauBordDroite);
        // colonnes 5, 6, 7, 8, 9
        assertTrue(MethodesBatailleNavale.peutPlacer(plateauBordDroite, 0, 5, 5, 'H'), "cas horizontal qui finit pile sur la dernière colonne");

        char[][] plateauBordBas = new char[10][10];
        MethodesBatailleNavale.remplitLePLateauVide(plateauBordBas);
        // lignes 5, 6, 7, 8, 9
        assertTrue(MethodesBatailleNavale.peutPlacer(plateauBordBas, 5, 0, 5, 'V'), "cas vertical qui finit pile sur la dernière ligne");

        char[][] plateauCoin = new char[10][10];
        MethodesBatailleNavale.remplitLePLateauVide(plateauCoin);
        // torpilleur (2 cases) dans le coin en bas à droite
        assertTrue(MethodesBatailleNavale.peutPlacer(plateauCoin, 9, 8, 2, 'H'), "cas horizontal dans le coin en bas à droite");

        // ----- bateau hors bornes -----

        char[][] plateauDepasseDroite = new char[10][10];
        MethodesBatailleNavale.remplitLePLateauVide(plateauDepasseDroite);
        // colonnes 6, 7, 8, 9, 10 : la colonne 10 n'existe pas
        assertFalse(MethodesBatailleNavale.peutPlacer(plateauDepasseDroite, 0, 6, 5, 'H'), "cas horizontal qui dépasse à droite");

        char[][] plateauDepasseBas = new char[10][10];
        MethodesBatailleNavale.remplitLePLateauVide(plateauDepasseBas);
        // lignes 6, 7, 8, 9, 10 : la ligne 10 n'existe pas
        assertFalse(MethodesBatailleNavale.peutPlacer(plateauDepasseBas, 6, 0, 5, 'V'), "cas vertical qui dépasse en bas");
    }

    @Test
    void ecritLesPseudos() {

        //  pseudo accepté du premier coup

        MethodesBatailleNavale.scString = new Scanner("Bob\n");
        assertEquals("Bob", MethodesBatailleNavale.ecritLesPseudos(1), "cas pseudo normal");

        MethodesBatailleNavale.scString = new Scanner("Jean Pierre\n");
        assertEquals("Jean Pierre", MethodesBatailleNavale.ecritLesPseudos(1), "cas pseudo avec un espace");

        //  pseudo aux bornes (accepté)

        MethodesBatailleNavale.scString = new Scanner("Al\n");
        assertEquals("Al", MethodesBatailleNavale.ecritLesPseudos(1), "cas pseudo de 2 caractères (borne basse)");

        MethodesBatailleNavale.scString = new Scanner("abcdefghijklmnopqrst\n"); // 20 caractères
        assertEquals("abcdefghijklmnopqrst", MethodesBatailleNavale.ecritLesPseudos(1), "cas pseudo de 20 caractères (borne haute)");

        //  pseudo hors bornes (refusé, puis le joueur en tape un bon)

        MethodesBatailleNavale.scString = new Scanner("\nAlice\n"); // 0 caractère
        assertEquals("Alice", MethodesBatailleNavale.ecritLesPseudos(1), "cas pseudo vide refusé");

        MethodesBatailleNavale.scString = new Scanner("A\nAlice\n"); // 1 caractère
        assertEquals("Alice", MethodesBatailleNavale.ecritLesPseudos(1), "cas pseudo de 1 caractère refusé");

        MethodesBatailleNavale.scString = new Scanner("abcdefghijklmnopqrstu\nAlice\n"); // 21 caractères
        assertEquals("Alice", MethodesBatailleNavale.ecritLesPseudos(1), "cas pseudo de 21 caractères refusé");

        //  plusieurs refus de suite

        MethodesBatailleNavale.scString = new Scanner("\nA\nabcdefghijklmnopqrstu\nAlice\n");
        assertEquals("Alice", MethodesBatailleNavale.ecritLesPseudos(1), "cas trois refus puis un pseudo correct");
    }

    @Test
    void metLettreMajPuisInt() {

        //  lettres majuscules aux bornes du plateau (A à J)

        assertEquals(0, MethodesBatailleNavale.metLettreMajPuisInt('A'), "cas majuscule A (première colonne)");
        assertEquals(9, MethodesBatailleNavale.metLettreMajPuisInt('J'), "cas majuscule J (dernière colonne)");


        //  lettres minuscules : même résultat que les majuscules

        assertEquals(0, MethodesBatailleNavale.metLettreMajPuisInt('a'), "cas minuscule a (première colonne)");
        assertEquals(9, MethodesBatailleNavale.metLettreMajPuisInt('j'), "cas minuscule j (dernière colonne)");

        //  caractères juste hors bornes (la méthode ne les refuse pas, elle renvoie un nombre qui sort de 0 à 9)

        assertEquals(10, MethodesBatailleNavale.metLettreMajPuisInt('K'), "cas majuscule K (juste après J)");
        assertEquals(10, MethodesBatailleNavale.metLettreMajPuisInt('k'), "cas minuscule k (juste après j)");
        assertEquals(-1, MethodesBatailleNavale.metLettreMajPuisInt('@'), "cas caractère juste avant A");

        // caractère qui n'est pas une lettre

        assertEquals(-16, MethodesBatailleNavale.metLettreMajPuisInt('1'), "cas chiffre 1");
    }





}

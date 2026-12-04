package games.nim;
import gamestests.nim.NimTests;

/**
 * Lance les tests de l'implémentation classique du jeu de Nim.
 */
public class Main{
    /**
     * Point d'entrée des tests du jeu de Nim.
     * @param args Les arguments en ligne de commande (non utilisés)
     */
    public static void main(String[] args) {
        boolean ok = true;
        NimTests nimTester = new NimTests();
        ok = ok && nimTester.testGetInitialNbMatches();
        ok = ok && nimTester.testGetCurrentNbMatches();
        ok = ok && nimTester.testGetCurrentPlayer();
        ok = ok && nimTester.testRemoveMatches();
        ok = ok && nimTester.testIsValid();
        ok = ok && nimTester.testIsOver();
        ok = ok && nimTester.testGetWinner();
        System.out.println(ok ? "All tests OK" : "At least one test KO");
    }
}
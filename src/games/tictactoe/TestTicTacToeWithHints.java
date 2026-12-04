package games.tictactoe;
import gamestests.tictactoe.TicTacToeWithHintsTests;

/**
 * Lance les tests de la variante du Morpion avec indices.
 */
public class TestTicTacToeWithHints {
    /**
     * Point d'entrée des tests du Morpion avec indices.
     * @param args Les arguments en ligne de commande (non utilisés)
     */
    public static void main(String[] args) {
        boolean ok = true;
        TicTacToeWithHintsTests tester = new TicTacToeWithHintsTests();
        ok = ok && tester.testGetCurrentPlayer();
        ok = ok && tester.testExecuteAndIsValid();
//        ok = ok && tester.testWins(); // si wins() est implementee
        ok = ok && tester.testGetWinner();
        ok = ok && tester.testIsOver();
        ok = ok && tester.testHints();
        System.out.println(ok ? "All tests OK" : "At least one test KO");
    }
}

package games.tictactoe;
import gamestests.tictactoe.TicTacToeTests;

/**
 * Lance les tests de l'implémentation classique du jeu de Morpion.
 */
public class Main{
    /**
     * Point d'entrée des tests du jeu de Morpion.
     * @param args Les arguments en ligne de commande (non utilisés)
     */
    public static void main(String[] args) {
        boolean ok = true;
        TicTacToeTests ticTacToeTester=new TicTacToeTests();
        ok = ok && ticTacToeTester.testGetCurrentPlayer();
        ok = ok && ticTacToeTester.testExecuteAndIsValid();
        ok = ok && ticTacToeTester.testGetWinner();
        ok = ok && ticTacToeTester.testIsOver();
        System.out.println(ok ? "All tests OK" : "At least one test KO");
    }
}
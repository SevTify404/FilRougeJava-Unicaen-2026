package games.players;

import gamestests.players.HumanTests;
import gamestests.players.NegamaxPlayerTests;
import gamestests.players.NegamaxPlayerWithCacheTests;
import gamestests.players.RandomPlayerTests;
import games.genericgames.Game;
import games.genericgames.Nim;
import games.genericgames.TicTacToe;

public class TestPlayers {
    public static void main(String[] args) {
        boolean ok = true;
        HumanTests humanTester = new HumanTests();
        // Change argument to true in next call to reactivate printing
        ok = ok && humanTester.testChooseMove(false);
        RandomPlayerTests randomTester = new RandomPlayerTests();
        ok = ok && randomTester.testChooseMove();
        NegamaxPlayerTests negamaxTester = new NegamaxPlayerTests();
        ok = ok && negamaxTester.testEvaluate();
        ok = ok && negamaxTester.testChooseMove();
        NegamaxPlayerWithCacheTests negamaxWithCacheTester = new NegamaxPlayerWithCacheTests();
        ok = ok && negamaxWithCacheTester.testNimEquals();
        ok = ok && negamaxWithCacheTester.testNimHashCode();
        ok = ok && negamaxWithCacheTester.testTicTacToeEquals();
        ok = ok && negamaxWithCacheTester.testTicTacToeHashCode();
        ok = ok && negamaxWithCacheTester.testEvaluate();
        ok = ok && negamaxWithCacheTester.testChooseMove();
        ok = ok && testNimAndTicTacToe();
        System.out.println(ok ? "All tests OK" : "At least one test KO");
    }

    private static boolean testNimAndTicTacToe() {
        Player first = new NegamaxPlayer();
        Player second = new NegamaxPlayer();
        Game nimThirteen = new Nim(13, 3, first, second);
        jouerJusquaLaFin(nimThirteen);
        if (nimThirteen.getWinner() != second) {
            return false;
        }

        first = new NegamaxPlayer();
        second = new NegamaxPlayer();
        Game nimFourteen = new Nim(14, 3, first, second);
        jouerJusquaLaFin(nimFourteen);
        if (nimFourteen.getWinner() != first) {
            return false;
        }

        first = new NegamaxPlayer();
        second = new NegamaxPlayer();
        Game ticTacToe = new TicTacToe(first, second);
        jouerJusquaLaFin(ticTacToe);
        if (ticTacToe.getWinner() != null) {
            return false;
        }

        first = new NegamaxPlayerWithCache();
        second = new NegamaxPlayerWithCache();
        Game nimAvecBeaucoupDAllumettes = new Nim(1000, 3, first, second);
        jouerJusquaLaFin(nimAvecBeaucoupDAllumettes);
        return nimAvecBeaucoupDAllumettes.getWinner() == first;
    }

    private static void jouerJusquaLaFin(Game game) {
        while (!game.isOver()) {
            Player joueurCourant = game.getCurrentPlayer();
            game.execute(joueurCourant.chooseMove(game));
        }
    }
}

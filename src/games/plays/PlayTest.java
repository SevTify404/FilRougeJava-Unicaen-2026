package games.plays;

import java.util.Random;
import java.util.Scanner;

import games.genericgames.Game;
import games.genericgames.Nim;
import games.genericgames.TicTacToe;
import games.genericgames.TicTacToeWithHints;
import games.players.Human;
import games.players.NegamaxPlayer;
import games.players.NegamaxPlayerWithCache;
import games.players.Player;
import games.players.RandomPlayer;
import games.utils.Utils;

/**
 * Configure et lance une partie en demandant les joueurs et le jeu à utiliser.
 */
public class PlayTest {
    
    /**
     * Point d'entrée permettant de configurer puis de lancer une partie.
     * @param args Les arguments en ligne de commande (non utilisés)
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Player player1 = choisirJoueur(scanner, 1);
        Player player2 = choisirJoueur(scanner, 2);
        Game game = choisirJeu(scanner, player1, player2);
        Orchestrator orchestrator = new Orchestrator(game);
        orchestrator.play();
        scanner.close();
    }

    /**
     * Demande à l'utilisateur de choisir le type et le nom du joueur.
     * @param scanner Le Scanner utilisé pour lire les choix
     * @param numeroJoueur Le numéro du joueur à configurer
     * @return Le joueur correspondant au choix effectué
     */
    private static Player choisirJoueur(Scanner scanner, int numeroJoueur) {
        System.out.println("Type du joueur " + numeroJoueur + " :");
        System.out.println("1. Humain");
        System.out.println("2. Aléatoire");
        System.out.println("3. Négamax");
        System.out.println("4. Négamax avec cache");

        int choix = Utils.recupererEntierAvecBornes(scanner, "Votre choix : ", 1, 4);
        return switch (choix) {
            case 1 -> {
                System.out.println("Nom du joueur : ");
                yield new Human(scanner.next(), scanner);
            }
            case 2 -> new RandomPlayer(new Random());
            case 3 -> new NegamaxPlayer();
            case 4 -> new NegamaxPlayerWithCache();
            default -> throw new IllegalStateException("Type de joueur inconnu");
        };
    }

    /**
     * Demande à l'utilisateur de choisir et de configurer le jeu.
     * @param scanner Le Scanner utilisé pour lire les choix
     * @param player1 Le premier joueur de la partie
     * @param player2 Le deuxième joueur de la partie
     * @return Le jeu correspondant au choix effectué
     */
    private static Game choisirJeu(Scanner scanner, Player player1, Player player2) {
        System.out.println("Jeu :");
        System.out.println("1. Nim");
        System.out.println("2. Morpion");
        System.out.println("3. Morpion avec indices");

        int choix = Utils.recupererEntierAvecBornes(scanner, "Votre choix : ", 1, 3);
        return switch (choix) {
            case 1 -> {
                int nombreAllumettes = Utils.recupererEntierAvecBornes(scanner,
                        "Nombre initial d'allumettes : ", 1, Integer.MAX_VALUE);
                int nombreMaximum = Utils.recupererEntierAvecBornes(scanner,
                        "Nombre maximal d'allumettes à retirer par coup : ", 1, nombreAllumettes);
                yield new Nim(nombreAllumettes, nombreMaximum, player1, player2);
            }
            case 2 -> new TicTacToe(player1, player2);
            case 3 -> new TicTacToeWithHints(player1, player2);
            default -> throw new IllegalStateException("Jeu inconnu");
        };
    }

}

package games.players;

import games.genericgames.Game;

/**
 * Joueur choisissant ses coups avec l'algorithme négamax.
 */
public class NegamaxPlayer implements Player {

    /**
     * Crée un joueur utilisant l'algorithme négamax.
     */
    public NegamaxPlayer() {
    }

    /**
     * Évalue une situation du point de vue du joueur courant.
     * @param uneGame La situation à évaluer
     * @return 1 si le joueur courant peut gagner, -1 s'il va perdre, et 0 pour un match nul
     */
    public int evaluate(Game uneGame) {
        if (uneGame.isOver()) {
            Player gagnant = uneGame.getWinner();
            if (gagnant == null) {
                return 0;
            }
            return gagnant.equals(uneGame.getCurrentPlayer()) ? 1 : -1;
        }

        int meilleureValeur = Integer.MIN_VALUE;
        for (int coup : uneGame.validMoves()) {
            Game copie = uneGame.copy();
            copie.execute(coup);
            meilleureValeur = Math.max(meilleureValeur, -evaluate(copie));
        }

        return meilleureValeur == Integer.MIN_VALUE ? 0 : meilleureValeur;
    }

    /**
     * Choisit un coup maximisant les chances de victoire du joueur courant.
     * @param uneGame La situation actuelle du jeu
     * @return Le coup choisi
     */
    @Override
    public int chooseMove(Game uneGame) {
        int meilleureValeur = Integer.MIN_VALUE;
        Integer meilleurCoup = null;

        for (int coup : uneGame.validMoves()) {
            Game copie = uneGame.copy();
            copie.execute(coup);
            int valeur = -evaluate(copie);
            if (valeur > meilleureValeur) {
                meilleureValeur = valeur;
                meilleurCoup = coup;
            }
        }

        if (meilleurCoup == null) {
            throw new IllegalStateException("Aucun coup valide dans cette situation");
        }
        return meilleurCoup;
    }
}
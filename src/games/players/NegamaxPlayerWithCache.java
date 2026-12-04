package games.players;

import games.genericgames.Game;

import java.util.HashMap;
import java.util.Map;

/**
 * Joueur négamax mémorisant les évaluations déjà calculées.
 */
public class NegamaxPlayerWithCache extends NegamaxPlayer {

    private final Map<Game, Integer> evaluations;

    /**
     * Crée un joueur négamax avec un cache d'évaluations vide.
     */
    public NegamaxPlayerWithCache() {
        this.evaluations = new HashMap<>();
    }

    /**
     * Retourne l'évaluation mémorisée ou calcule et mémorise celle-ci.
     * @param uneGame La situation à évaluer
     * @return La valeur de la situation du point de vue du joueur courant
     */
    @Override
    public int evaluate(Game uneGame) {
        Integer valeurEnCache = evaluations.get(uneGame);
        if (valeurEnCache != null) {
            return valeurEnCache;
        }

        int valeur = super.evaluate(uneGame);
        evaluations.put(uneGame.copy(), valeur);
        return valeur;
    }
}
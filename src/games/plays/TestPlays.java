package games.plays;

import gamestests.plays.OrchestratorTests;

/**
 * Lance les tests de l'orchestrateur de partie.
 */
public class TestPlays {
    /**
     * Point d'entrée des tests de l'orchestrateur.
     * @param args Les arguments en ligne de commande (non utilisés)
     */
    public static void main(String[] args) {
        boolean ok = true;
        OrchestratorTests tester = new OrchestratorTests();
        // Change argument to true in next call to reactivate printing
        ok = ok && tester.testPlay(false);
        System.out.println(ok ? "All tests OK" : "At least one test KO");
    }
}

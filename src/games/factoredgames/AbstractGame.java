package games.factoredgames;

/**
 * Classe de base des jeux à deux joueurs, gérant le joueur courant et son nom.
 */
public abstract class AbstractGame {

    private final String nomJoueurUn;
    private final String nomJoueurDeux;
    protected  boolean joueurCourantEstJ1; // True si le coup suivant est celui du joueur 1, false sinon

    /**
     * Initialise une partie avec les noms des deux joueurs.
     * @param nomJoueurUn Le nom du premier joueur
     * @param nomJoueurDeux Le nom du deuxième joueur
     */
    public AbstractGame(String nomJoueurUn, String nomJoueurDeux) {
        this.nomJoueurUn = nomJoueurUn;
        this.nomJoueurDeux = nomJoueurDeux;
        this.joueurCourantEstJ1 = true;
    }


    /**
     * Exécute la logique spécifique du jeu pour le coup fourni.
     * @param coup Le coup à exécuter
     */
    protected abstract void doExecute(int coup);

    /**
     * Exécute un coup puis passe le tour à l'autre joueur.
     * @param coup Le coup à exécuter
     */
    public void execute(int coup){
        doExecute(coup);
        this.changerJoueurCourant();
    }

    /**
     * @return Le libellé du joueur courant ("Joueur 1" ou "Joueur 2")
     */
    public String getLibelleJoueurCourant() {
        return joueurCourantEstJ1 ? "Joueur 1" : "Joueur 2";
    }
    
    /**
     * Retourne le nom du joueur correspondant à l'indicateur fourni.
     * @param estJ1 True pour le premier joueur, false pour le deuxième
     * @return Le nom du joueur correspondant
     */
    protected String nomJoueurParRapportAuBooleen(boolean estJ1){
        return estJ1 ? this.nomJoueurUn : this.nomJoueurDeux;
    }
    /**
     * @return Le joueur qui doit jouer le prochain coup
     */
    public String getCurrentPlayer() {
        return joueurCourantEstJ1 ? nomJoueurUn : nomJoueurDeux;
    }


    /**
     * Change le joueur actif pour l'autre joueur
     */
    protected  void changerJoueurCourant() {
        this.joueurCourantEstJ1 = !this.joueurCourantEstJ1;
    }
}

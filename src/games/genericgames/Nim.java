package games.genericgames;

import games.players.Player;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Implémentation du jeu de Nim pour l'interface générique des jeux.
 */
public class Nim extends AbstractGame{

    private final int tailleInitialeDuTas;
    private final int nombreMaxAlumetteRetirableEnUnCoup;
    private int nombreCourantAlumettes;



    /**
     * Instancie un nouvel objet de type Nim representant une partie
     * @param tailleInitialeDuTas Le nombre d'allumettes initial pour le jeu
     * @param nombreMaxAlumetteRetirableEnUnCoup Le nombre maximal d'allumettes retirable en un coup
     * @param nomJoueurUn Le nom du premier joueur
     * @param nomJoueurDeux Le nom du deuxieme joueur
     */
    public Nim(int tailleInitialeDuTas, int nombreMaxAlumetteRetirableEnUnCoup,
            Player nomJoueurUn, Player nomJoueurDeux
    ) {
        if (nombreMaxAlumetteRetirableEnUnCoup < 1) {
            throw new IllegalArgumentException("Le nombre maximal d'allumettes retirable doit être supérieur ou égal à 1");
        }
        if (tailleInitialeDuTas < 0) {
            throw new IllegalArgumentException("Le tas initial ne peut pas être négatif");
        }
        super(nomJoueurUn, nomJoueurDeux);
        this.tailleInitialeDuTas = tailleInitialeDuTas;
        this.nombreMaxAlumetteRetirableEnUnCoup = Math.min(nombreMaxAlumetteRetirableEnUnCoup, tailleInitialeDuTas);
        this.nombreCourantAlumettes = tailleInitialeDuTas;
    }

    /**
     * @return Le nombre d'allumettes initial
     */
    public int getInitialNbMatches() {
        return this.tailleInitialeDuTas;
    }


    /**
     * @return Le nombre d'allumettes restant actuel dans le jeu
     */
    public int getCurrentNbMatches() {
        return this.nombreCourantAlumettes;
    }

    /**
     * @return La situation actuelle du jeu
     */
    @Override
    public String situationToString() {
        return "Il reste : " + getCurrentNbMatches() + " allumetes" + System.lineSeparator() + "Le joueur suivant est : " + getCurrentPlayer();
    }

    /**
     * Retire les allumettes en un coup et change le joueur actif
     * @param nombreAllumettesARetirer Le nombre d'allumettes à retirer dans le coup
     */
    @Override 
    protected void doExecute(int nombreAllumettesARetirer) {

        if (isValid(nombreAllumettesARetirer)) {
            this.nombreCourantAlumettes = this.nombreCourantAlumettes - nombreAllumettesARetirer;
        }


    }


    /**
     * Vérifie si un coup est jouable par rapport à la situation courante du jeu.
     * Un coup est valide si le nombre d'allumettes à retirer est strictement positif,
     * inférieur ou égal au maximum autorisé et inférieur ou égal au nombre d'allumettes restantes.
     * @param nombreAllumettesARetirer Le nombre d'allumettes à retirer dans le coup
     * @return Un booléen indiquant si le coup est valide ou pas, true si le coup est valide, false sinon
     */
    @Override
    public boolean isValid(int nombreAllumettesARetirer) {
        return !(nombreAllumettesARetirer <= 0
                || nombreAllumettesARetirer > this.nombreMaxAlumetteRetirableEnUnCoup
                || nombreAllumettesARetirer > this.getCurrentNbMatches());
    }

    /**
     * Vérifie si le jeu est terminé ou pas
     * @return Un booléen indiquant si le jeu est terminé, true si le jeu est terminé, false sinon
     */
    @Override 
    public boolean isOver() {
        return this.getCurrentNbMatches() == 0;
    }


    /**
     * Retourne le nom du gagnant si le jeu est terminé et que quelqu'un a gagné
     * @return Le nom du gagnant si le jeu est terminé et qu'il y'a un gagnant, sinon la méthode renvoie null
     */
    @Override 
    public Player getWinner() {
        if (!this.isOver()) {
            return null;
        }

        // Si le dernier coup a retirer la derniere allumette alors celui qui l'a fait est le perdant
        //Vu que la méthode removeMatches se charge de changer le jouer courant apres chaque coup, donc le joueur courant actuel
        // devrait etre celui qui a gagné

        return this.getCurrentPlayer();
    }

    /**
     * Retourne la liste des coups valides possibles dans l'état actuel du jeu.
     * Pour Nim, ce sont les nombres d'allumettes retirables (de 1 au minimum
     * entre le maximum autorisé et le nombre d'allumettes restantes).
     * @return Une liste d'entiers représentant les coups valides
     */
    @Override
    public List<Integer> validMoves() {
        ArrayList<Integer> coupValides = new ArrayList<>();

        if (this.nombreCourantAlumettes > this.nombreMaxAlumetteRetirableEnUnCoup) {
            for (int i = 1; i <= this.nombreMaxAlumetteRetirableEnUnCoup; i++) {
                coupValides.add(i);
            }
        }else{
            for (int i = 1; i <= this.nombreCourantAlumettes; i++) {
                coupValides.add(i);
            }
        }

        return coupValides;
    }

    /**
     * Convertit un coup en une représentation textuelle lisible.
     * Pour Nim, indique le nombre d'allumettes à retirer.
     * @param entierBase3 Le nombre d'allumettes à retirer
     * @return Une chaîne décrivant le coup
     */
    @Override
    public String moveToString(int entierBase3) {
        return "Coup voulant retirer " + entierBase3 + " allumetes";
    }

    /**
     * Crée une copie profonde de l'état actuel du jeu.
     * La copie inclut le nombre d'allumettes restantes et le joueur courant.
     * @return Une nouvelle instance de Nim avec le même état que celui-ci
     */
    @Override
    public Game copy() {

        Nim laCopie = new Nim(
            tailleInitialeDuTas, nombreMaxAlumetteRetirableEnUnCoup,
            getJoueurUn(), getJoueurDeux()
        );

        laCopie.nombreCourantAlumettes = this.nombreCourantAlumettes;
        laCopie.joueurCourantEstJ1 = this.joueurCourantEstJ1;

        return laCopie;
    }

    /**
     * Compare cette partie de Nim à un autre objet selon ses règles et son état courant.
     * @param o L'objet à comparer
     * @return True si l'objet représente le même état de partie, false sinon
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Nim nim)) return false;
        return tailleInitialeDuTas == nim.tailleInitialeDuTas
                && nombreMaxAlumetteRetirableEnUnCoup == nim.nombreMaxAlumetteRetirableEnUnCoup
                && nombreCourantAlumettes == nim.nombreCourantAlumettes
                && joueurCourantEstJ1 == nim.joueurCourantEstJ1
                && Objects.equals(getJoueurUn(), nim.getJoueurUn())
                && Objects.equals(getJoueurDeux(), nim.getJoueurDeux());
    }

    /**
     * Calcule le code de hachage à partir des règles et de l'état courant de la partie.
     * @return Le code de hachage de cette partie
     */
    @Override
    public int hashCode() {
        return Objects.hash(tailleInitialeDuTas, nombreMaxAlumetteRetirableEnUnCoup,
                nombreCourantAlumettes, joueurCourantEstJ1, getJoueurUn(), getJoueurDeux());
    }


}

package games.genericgames;

import games.players.Player;
import games.utils.Utils;

import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;
import java.util.Objects;


/**
 * Implémentation du jeu de Morpion pour l'interface générique des jeux.
 */
public class TicTacToe extends AbstractGame {

    protected String[][] grille;
    protected String SEPARATEUR = " ";
    /**
     * Instancie un nouvel objet de type TicTacToe representant une partie
     * @param nomJoueurUn Le nom du premier joueur
     * @param nomJoueurDeux Le nom du deuxieme joueur
     */
    public TicTacToe(Player nomJoueurUn, Player nomJoueurDeux) {
        super(nomJoueurUn, nomJoueurDeux);
        this.grille = new String[3][3];
    }


    /**
     * Execute un coup en plaçant le symbole du joueur courant sur la grille et change le joueur actif
     * @param entierBase3 L'entier en base 3 (0-8)
     */
    @Override 
    protected void doExecute(int entierBase3) {
        //X pour le joueur 1 et O pour le joueur 2
        int ligne = Utils.trouverLigneDepuisEntierBase3(entierBase3);
        int colonne = Utils.trouverColonneDepuisEntierBase3(entierBase3);
        this.grille[ligne][colonne] = this.retrouverCaractereDeGrille(joueurCourantEstJ1);
    }

    /**
     * Vérifie si un coup est jouable par rapport à la situation courante du jeu
     * @param entierBase3 L'entier en base 3 (0-8)
     * @return Un booléen indiquant si le coup est valide ou pas, true si le coup est valide, false sinon
     */
    @Override
    public boolean isValid(int entierBase3) {

        int ligne = Utils.trouverLigneDepuisEntierBase3(entierBase3);
        int colonne = Utils.trouverColonneDepuisEntierBase3(entierBase3);

        if (ligne >= 3 || ligne < 0) {
            return false;
        }
        if (colonne >= 3 || colonne < 0) {
            return false;
        }

        return this.grille[ligne][colonne] == null;
    }

    /**
     * Retourne le pattern gagnant par rapport au joueur
     * @param estJ1 True si le joueur est le joueur 1, false sinon
     * @return Le pattern gagnant, XXX ou OOO selon le joueur
     */
    protected String retrouverPatternGagnant(boolean estJ1){
        return retrouverCaractereDeGrille(estJ1).repeat(3);
    }

    /**
     * Retourne le symbole correspondant au joueur
     * @param estJ1 True si le joueur est le joueur 1, false sinon
     * @return Le symbole "X" pour le joueur 1, "O" pour le joueur 2
     */
    protected String retrouverCaractereDeGrille(boolean estJ1) {
        return estJ1 ? "X" : "O";
    }

    /**
     * Vérifie si un joueur a gagné en formant une ligne de 3 symboles alignés
     * @param estJ1 Le joueur à vérifier
     * @param ligne La ligne de départ
     * @param colonne La colonne de départ
     * @param deltaLigne L'incrément pour les lignes
     * @param deltaColonne L'incrément pour les colonnes
     * @return True si le joueur a gagné avec cette combinaison, false sinon
     */
    public boolean wins(boolean estJ1, int ligne, int colonne, int deltaLigne, int deltaColonne) {

        // On crée une String avec l'allignement gagnant afin de comparer avec l'alignement calculé
        String patternGagnant = retrouverPatternGagnant(estJ1);

        // (row, column), (row + deltaRow, column + deltaColumn), (row + 2 × deltaRow, column +
        //2 × deltaColumn)
        String patternGrilleObtenu = this.grille[ligne][colonne]
                + this.grille[ligne + deltaLigne][colonne + deltaColonne]
                + this.grille[ligne + (2 * deltaLigne)][colonne + (2 * deltaColonne)];

        return patternGagnant.equals(patternGrilleObtenu);

    }

    /**
     * Vérifie si un joueur a gagné en formant une ligne horizontale de 3 symboles alignés.
     * @param estJ1 True si le joueur à vérifier est le joueur 1, false sinon
     * @return True si le joueur a gagné avec une ligne horizontale, false sinon
     */
    protected boolean verifierLignesGagnantes(boolean estJ1) {
        return wins(estJ1, 0, 0, 0, 1)
                || wins(estJ1, 1, 0, 0, 1)
                || wins(estJ1, 2, 0, 0, 1);
    }

    /**
     * Vérifie si un joueur a gagné en formant une colonne verticale de 3 symboles alignés.
     * @param estJ1 True si le joueur à vérifier est le joueur 1, false sinon
     * @return True si le joueur a gagné avec une colonne verticale, false sinon
     */
    protected boolean verifierColonnesGagnantes(boolean estJ1) {
        return wins(estJ1, 0, 0, 1, 0)
                || wins(estJ1, 0, 1, 1, 0)
                || wins(estJ1, 0, 2, 1, 0);
    }

    /**
     * Vérifie si un joueur a gagné en formant une diagonale de 3 symboles alignés.
     * @param estJ1 True si le joueur à vérifier est le joueur 1, false sinon
     * @return True si le joueur a gagné avec une diagonale, false sinon
     */
    protected boolean verifierDiagonalesGagnantes(boolean estJ1) {
        return wins(estJ1, 0, 0, 1, 1)
                || wins(estJ1, 2, 0, -1, 1);
    }


    /**
     * Retourne le nom du gagnant si le jeu est terminé et que quelqu'un a gagné
     * @return Le nom du gagnant si le jeu est terminé et qu'il y'a un gagnant, sinon la méthode renvoie null
     */
    @Override 
    public Player getWinner() {

        // Tableau pour representer les deux joueurs
        // True represente J1
        // False represente J2
        boolean[] tabJoueurs = {true, false};

        for (boolean joueurBool:  tabJoueurs) {

            // Les combos possibles pour win
            boolean victoire = verifierColonnesGagnantes(joueurBool) ||
                    verifierLignesGagnantes(joueurBool) ||
                    verifierDiagonalesGagnantes(joueurBool);

            if (victoire) {
                return nomJoueurParRapportAuBooleen(joueurBool);
            }
        }
        return null;
    }

    /**
     * Construit l'en-tête de la représentation textuelle de la situation du jeu,
     * contenant les numéros de colonnes.
     * @return La chaîne représentant l'en-tête de la situation
     */
    protected String dessinnerEnteteSituation() {
        String situationString = "";
        situationString += SEPARATEUR + SEPARATEUR;

        // La ligne des nombres
        situationString += ("0" + SEPARATEUR + "1" + SEPARATEUR + "2");
        situationString += System.lineSeparator();

        return situationString;
    }

    /**
     * Construit la représentation textuelle du tableau de jeu en ajoutant le contenu
     * de chaque case de la grille à la chaîne fournie.
     * Les cases vides sont représentées par ".".
     * @param situationString La chaîne de base contenant l'en-tête de la situation
     * @return La chaîne complète représentant le tableau de jeu
     */
    protected String dessinerTableauSituation(String situationString) {
        int ligneCourante = 0;
        for (String[] ligne : this.grille) {
            situationString += String.valueOf(ligneCourante);
            situationString += SEPARATEUR;
            for (String elementCourant : ligne) {
                situationString += elementCourant == null ? "." : elementCourant;
                situationString += SEPARATEUR;
            }

            situationString += System.lineSeparator();
            ligneCourante++;
        }

        return situationString;
    }


    /**
     * @return La situation actuelle du jeu sous forme de chaîne de caractères
     */
    @Override 
    public String situationToString() {
        return dessinerTableauSituation(this.dessinnerEnteteSituation());
    }

    /**
     * Vérifie si le jeu est terminé ou pas
     * @return Un booléen indiquant si le jeu est terminé, true si le jeu est terminé, false sinon
     */
    @Override 
    public boolean isOver() {
        if (getWinner() != null) {
            return true;
        }

        for (String[] ligne : this.grille) {
            for (String uneCase : ligne) {
                if (uneCase == null) {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * Retourne la liste des coups valides possibles dans l'état actuel du jeu.
     * Pour le Morpion, ce sont les cases vides de la grille.
     * @return Une liste d'entiers représentant les positions des cases vides (0-8)
     */
    @Override
    public List<Integer> validMoves() {
        
        ArrayList<Integer> coupsValides = new ArrayList<>();

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (this.grille[i][j] == null) {
                    coupsValides.add(
                        Utils.positionVersEntierBase3(i, j)
                    );
                }
            }
        }
//        System.out.println("Taille recup : " + coupsValides.size());
        return coupsValides;
    }


    /**
     * Convertit un coup en une représentation textuelle lisible.
     * Pour le Morpion, indique les coordonnées de la case jouée.
     * @param entierBase3 L'entier en base 3 (0-8) représentant le coup
     * @return Une chaîne décrivant le coup sous la forme "Coup sur la case [ligne][colonne]"
     */
    @Override
    public String moveToString(int entierBase3) {
        return "Coup sur la case [" + Utils.trouverLigneDepuisEntierBase3(entierBase3) + "][" + Utils.trouverColonneDepuisEntierBase3(entierBase3) + "]";
    }

    /**
     * Crée une copie profonde de la grille de jeu actuelle.
     * @return Un nouveau tableau 3x3 contenant les mêmes valeurs que la grille actuelle
     */
    private String[][] copieProfondeGrille(){
        String[][] nouveauTableau = new String[3][3];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                nouveauTableau[i][j] = this.grille[i][j];
            }
        }

        return nouveauTableau;
    }

    /**
     * Crée une copie profonde de l'état actuel du jeu.
     * La copie inclut la grille et le joueur courant.
     * @return Une nouvelle instance de TicTacToe avec le même état que celui-ci
     */
    @Override
    public Game copy() {
        TicTacToe nouveauJeu = new TicTacToe(getJoueurUn(), getJoueurDeux());
        nouveauJeu.grille = copieProfondeGrille();
        nouveauJeu.joueurCourantEstJ1 = this.joueurCourantEstJ1;

        return nouveauJeu;
    }

    /**
     * Compare cette partie de Morpion à un autre objet selon son plateau et son état courant.
     * @param o L'objet à comparer
     * @return True si l'objet représente le même état de partie, false sinon
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof TicTacToe ticTacToe)) return false;
        return joueurCourantEstJ1 == ticTacToe.joueurCourantEstJ1
                && Objects.equals(getJoueurUn(), ticTacToe.getJoueurUn())
                && Objects.equals(getJoueurDeux(), ticTacToe.getJoueurDeux())
                && Arrays.deepEquals(grille, ticTacToe.grille);
    }

    /**
     * Calcule le code de hachage à partir du plateau et de l'état courant de la partie.
     * @return Le code de hachage de cette partie
     */
    @Override
    public int hashCode() {
        return Objects.hash(getJoueurUn(), getJoueurDeux(), joueurCourantEstJ1,
                Arrays.deepHashCode(grille));
    }
}

package testgit;

import java.util.Random;

public class Combinaison {

    public static final int TAILLE = 4;

    private Couleur[] couleurs;

    // Constructeur : crée une combinaison à partir d'un tableau de couleurs
    public Combinaison(Couleur[] couleurs) {
        this.couleurs = couleurs;
    }

    // Crée une combinaison au hasard
    public static Combinaison aleatoire() {
        Random random = new Random();
        Couleur[] toutes = Couleur.values();
        Couleur[] tirage = new Couleur[TAILLE];
        for (int i = 0; i < TAILLE; i++) {
            tirage[i] = toutes[random.nextInt(toutes.length)];
        }
        return new Combinaison(tirage);
    }

    // Retourne la couleur à une position (0 à 3)
    public Couleur getCouleur(int position) {
        return couleurs[position];
    }

    // Pour pouvoir afficher la combinaison avec println
    @Override
    public String toString() {
        String texte = "";
        for (int i = 0; i < TAILLE; i++) {
            texte = texte + couleurs[i] + " ";
        }
        return texte;
    }
        // Compte les couleurs bien placées (même couleur, même position)
    public int bienPlaces(Combinaison autre) {
        int compteur = 0;
        for (int i = 0; i < TAILLE; i++) {
            if (couleurs[i] == autre.getCouleur(i)) {
                compteur++;
            }
        }
        return compteur;
    }

    // Compte les couleurs présentes mais mal placées
    public int malPlaces(Combinaison autre) {
        int nbCouleurs = Couleur.values().length;
        int[] nbDansSecret = new int[nbCouleurs];
        int[] nbDansPropo = new int[nbCouleurs];

        // On compte combien de fois chaque couleur apparaît dans chaque combinaison
        for (int i = 0; i < TAILLE; i++) {
            nbDansSecret[couleurs[i].ordinal()]++;
            nbDansPropo[autre.getCouleur(i).ordinal()]++;
        }

        // Pour chaque couleur, on garde le plus petit des deux nombres
        int communes = 0;
        for (int c = 0; c < nbCouleurs; c++) {
            communes = communes + Math.min(nbDansSecret[c], nbDansPropo[c]);
        }

        // Les couleurs communes qui ne sont pas bien placées sont mal placées
        return communes - bienPlaces(autre);
    }
}
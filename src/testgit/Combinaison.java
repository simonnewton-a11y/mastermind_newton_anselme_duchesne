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
}
package testgit;

import java.util.Scanner;

public class Main {

    public static final int ESSAIS_MAX = 10;

    public static void main(String[] args) {
        Scanner clavier = new Scanner(System.in);

        System.out.println("Bonjour, bienvenue dans le MasterMind de la Team Raquettes");
        System.out.println("Je vais vous expliquer les regles :");
        System.out.println("Vous allez devoir trouver une combinaison de " + Combinaison.TAILLE + " couleurs.");
        System.out.println("Il y a " + Couleur.values().length + " couleurs");  
        System.out.println("Couleurs possibles : ROUGE, BLEU, VERT, JAUNE, ORANGE, MAUVE");
        System.out.println("Une couleur peut se repeter plusieurs fois dans le code.");
        System.out.println("Pour t'aider a trouver la combinaison secrete, tu vas avoir 2 informations a chaque proposition que tu fais");
        System.out.println("Le nombre de couleurs bien place ");
        System.out.println("Le nombre de couleurs mal place ");
        System.out.println("Tapez " + Combinaison.TAILLE + " initiales de couleurs separees par des espaces, par exemple : R B V J");
        System.out.println("Vous avez " + ESSAIS_MAX + " essais.");
        System.out.println();

        Combinaison secrete = Combinaison.aleatoire();
        boolean gagne = false;
        int essai = 1;

        while (essai <= ESSAIS_MAX && !gagne) {
            System.out.println("Essai " + essai + "/" + ESSAIS_MAX);
            Combinaison proposition = lireCombinaison(clavier);

            int bien = secrete.bienPlaces(proposition);
            int mal = secrete.malPlaces(proposition);
            System.out.println("Bien places : " + bien + " | Mal places : " + mal);
            System.out.println();

            if (bien == Combinaison.TAILLE) {
                gagne = true;
            }
            essai++;
        }

        if (gagne) {
            System.out.println("Bravo, vous avez trouve en " + (essai - 1) + " essai(s) !");
        } else {
            System.out.println("Perdu ! La combinaison etait : " + secrete);
        }
    }

    // Demande une combinaison au joueur, et redemande tant que la saisie est invalide
    private static Combinaison lireCombinaison(Scanner clavier) {
        while (true) {
            System.out.print("Que choisir entre R B V J O ou M ? ");
            System.out.print("Ta proposition : ");
            String ligne = clavier.nextLine().trim();
            String[] mots = ligne.split("\\s+");

            if (mots.length != Combinaison.TAILLE) {
                System.out.println("Il faut exactement " + Combinaison.TAILLE + " couleurs.");
                continue;
            }

            Couleur[] couleurs = new Couleur[Combinaison.TAILLE];
            boolean valide = true;
            for (int i = 0; i < mots.length; i++) {
                try {
                    couleurs[i] = Couleur.valueOf(mots[i].toUpperCase());
                } catch (IllegalArgumentException e) {
                    System.out.println("Couleur inconnue : " + mots[i]);
                    valide = false;
                    break;
                }
            }

            if (valide) {
                return new Combinaison(couleurs);
            }
        }
    }
}
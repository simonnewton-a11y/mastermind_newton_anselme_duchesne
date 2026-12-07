  /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package testgit;

/**
 *
 * @author simon
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
Couleur c = Couleur.BLEU;
System.out.println("Bonjour, bienvenue dans le MasterMind de la Team Raquettes");
System.out.println("Vous allez devoir trouver une combinaison de 4 couleurs.");
System.out.println("Il y a " + Couleur.values().length + " couleurs");
System.out.println("ROUGE, BLEU, VERT, JAUNE, ORANGE, MAUVE");
System.out.println("Une couleur peut se repeter plusieurs fois dans le code");
Combinaison secrete = Combinaison.aleatoire();
System.out.println("Combinaison secrete : " + secrete);
System.out.println("Premiere couleur : " + secrete.getCouleur(0));
}

}

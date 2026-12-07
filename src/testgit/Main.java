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
Combinaison secrete = new Combinaison(new Couleur[]{Couleur.ROUGE, Couleur.BLEU, Couleur.VERT, Couleur.JAUNE});

Combinaison test1 = new Combinaison(new Couleur[]{Couleur.ROUGE, Couleur.VERT, Couleur.BLEU, Couleur.ORANGE});
System.out.println("Test 1 : bien places = " + secrete.bienPlaces(test1) + ", mal places = " + secrete.malPlaces(test1));

Combinaison test2 = new Combinaison(new Couleur[]{Couleur.ROUGE, Couleur.ROUGE, Couleur.ROUGE, Couleur.ROUGE});
System.out.println("Test 2 : bien places = " + secrete.bienPlaces(test2) + ", mal places = " + secrete.malPlaces(test2));

System.out.println("Test 3 : bien places = " + secrete.bienPlaces(secrete) + ", mal places = " + secrete.malPlaces(secrete));
}

}

package testgit;
import javax.swing.JFrame;
import java.awt.GridLayout;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import javax.swing.JOptionPane;

/**
 *
 * @author table
 */
public class MainGraphique {

    public static void main(String[] args) {

        // Création de la combinaison JJOO
        Couleur[] couleurs = {
            Couleur.J,
            Couleur.J,
            Couleur.O,
            Couleur.O
        };

        Combinaison proposition = new Combinaison(couleurs);

        // Résultat : 0 bien placé et 0 mal placé
        Resultat resultat = new Resultat(0, 0);

        // Création de l'essai
        Essai essai = new Essai(proposition, resultat);

        // Création des deux lignes
        LigneGraphique ligne1 = new LigneGraphique(1);
        LigneGraphique ligne2 = new LigneGraphique(2);

        // Affichage des lignes
        ligne1.afficher(essai);
        ligne2.afficher(null);

        // Création de la fenêtre
        JFrame fenetre = new JFrame("Test LigneGraphique");
        fenetre.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        fenetre.setLayout(new GridLayout(2, 1));

        fenetre.add(ligne1);
        fenetre.add(ligne2);

        fenetre.pack();
        fenetre.setLocationRelativeTo(null);
        fenetre.setVisible(true);
    }

}

package testgit;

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
        PionGraphique pion = new PionGraphique();

        pion.afficher("J");
        JOptionPane.showMessageDialog(null, pion);

        pion.afficher("");
        JOptionPane.showMessageDialog(null, pion);
    }

}




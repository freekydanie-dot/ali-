package tp_s4s5;

import java.util.Scanner;

public class StockKiosque {
    public static void main(String[] args) {
        int n = 11;

        String[] produits = {"Cahier", "Stylo", "Crayon", "Gomme", "Regle", "Classeur"};
        double[] prix = {500.0, 150.0, 100.0, 200.0, 300.0, 1200.0};
        int[] quantites = {10 + n, 45, 60, 30, 25, 12};

        System.out.println("Produit		Prix (F)	Quantite");
        System.out.println("----------------------------------------");
        for (int i = 0; i < produits.length; i++) {
            System.out.println(produits[i] + "		" + prix[i] + "		" + quantites[i]);
        }

        double valeurTotale = 0;
        for (int i = 0; i < produits.length; i++) {
            valeurTotale = valeurTotale + (prix[i] * quantites[i]);
        }
        System.out.println();
        System.out.println("Valeur totale du stock : " + valeurTotale + " F");

        int indiceMax = 0;
        int indiceMin = 0;
        for (int i = 1; i < prix.length; i++) {
            if (prix[i] > prix[indiceMax]) {
                indiceMax = i;
            }
            if (prix[i] < prix[indiceMin]) {
                indiceMin = i;
            }
        }
        System.out.println("Produit le plus cher : " + produits[indiceMax] + " (" + prix[indiceMax] + " F)");
        System.out.println("Produit le moins cher : " + produits[indiceMin] + " (" + prix[indiceMin] + " F)");

        Scanner clavier = new Scanner(System.in);
        System.out.println();
        System.out.print("Entrez le nom du produit a rechercher : ");
        String recherche = clavier.nextLine();

        boolean trouve = false;
        for (int i = 0; i < produits.length; i++) {
            if (produits[i].equals(recherche)) {
                System.out.println("Produit trouve : " + produits[i] + " - Prix : " + prix[i] + " F - Quantite : " + quantites[i]);
                trouve = true;
            }
        }
        if (trouve == false) {
            System.out.println("produit non trouve");
        }
        clavier.close();
    }
}

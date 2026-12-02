package tp_s4s5;

public class OutilsStock {

    public static double valeurTotale(double[] prix, int[] quantites) {
        double total = 0;
        for (int i = 0; i < prix.length; i++) {
            total = total + (prix[i] * quantites[i]);
        }
        return total;
    }

    public static int indiceProduit(String nom, String[] produits) {
        for (int i = 0; i < produits.length; i++) {
            if (produits[i].equals(nom)) {
                return i;
            }
        }
        return -1;
    }

    public static double prixMoyen(double[] prix) {
        double somme = 0;
        for (int i = 0; i < prix.length; i++) {
            somme = somme + prix[i];
        }
        double moyenne = somme / prix.length;
        return moyenne;
    }

    public static void appliquerRemise(double[] prix, double taux) {
        for (int i = 0; i < prix.length; i++) {
            prix[i] = prix[i] - (prix[i] * taux / 100.0);
        }
    }

    public static void afficher(String[] produits, double[] prix, int[] quantites) {
        System.out.println("Produit		Prix (F)	Quantite");
        System.out.println("----------------------------------------");
        for (int i = 0; i < produits.length; i++) {
            System.out.println(produits[i] + "		" + prix[i] + "		" + quantites[i]);
        }
    }

    public static void afficher(String nom, String[] produits, double[] prix, int[] quantites) {
        int indice = indiceProduit(nom, produits);
        if (indice != -1) {
            System.out.println("Detail : " + produits[indice] + " | Prix : " + prix[indice] + " F | Quantite : " + quantites[indice]);
        } else {
            System.out.println("produit non trouve");
        }
    }

    public static void main(String[] args) {
        int n = 11;
        String[] produits = {"Cahier", "Stylo", "Crayon", "Gomme", "Regle", "Classeur"};
        double[] prix = {500.0, 150.0, 100.0, 200.0, 300.0, 1200.0};
        int[] quantites = {10 + n, 45, 60, 30, 25, 12};

        System.out.println("=== STOCK INITIAL ===");
        afficher(produits, prix, quantites);
        System.out.println();
        System.out.println("Valeur totale : " + valeurTotale(prix, quantites) + " F");
        System.out.println("Prix moyen : " + prixMoyen(prix) + " F");
        System.out.println();

        afficher("Stylo", produits, prix, quantites);
        afficher("Trousse", produits, prix, quantites);

        System.out.println();
        System.out.println("=== APRES REMISE DE 10% ===");
        appliquerRemise(prix, 10.0);
        afficher(produits, prix, quantites);
        System.out.println();
        System.out.println("Nouvelle valeur totale : " + valeurTotale(prix, quantites) + " F");
        System.out.println("Nouveau prix moyen : " + prixMoyen(prix) + " F");
    }
}
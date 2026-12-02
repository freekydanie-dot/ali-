package tp_s4s5;

public class VentesSemaine {

    public static int totalParProduit(int[][] ventes, int indiceProduit) {
        int total = 0;
        for (int j = 0; j < ventes[indiceProduit].length; j++) {
            total = total + ventes[indiceProduit][j];
        }
        return total;
    }

    public static int totalParJour(int[][] ventes, int indiceJour) {
        int total = 0;
        for (int i = 0; i < ventes.length; i++) {
            total = total + ventes[i][indiceJour];
        }
        return total;
    }

    public static int meilleurJour(int[][] ventes) {
        int indiceMeilleur = 0;
        int maxVentes = totalParJour(ventes, 0);
        for (int j = 1; j < ventes[0].length; j++) {
            int totalJour = totalParJour(ventes, j);
            if (totalJour > maxVentes) {
                maxVentes = totalJour;
                indiceMeilleur = j;
            }
        }
        return indiceMeilleur;
    }

    public static double chiffreAffaires(int[][] ventes, double[] prix) {
        double ca = 0;
        for (int i = 0; i < ventes.length; i++) {
            int quantiteVendue = totalParProduit(ventes, i);
            ca = ca + (quantiteVendue * prix[i]);
        }
        return ca;
    }

    public static void main(String[] args) {
        int n = 11;
        String[] produits = {"Cahier", "Stylo", "Crayon", "Gomme", "Regle"};
        double[] prix = {500.0, 150.0, 100.0, 200.0, 300.0};
        String[] jours = {"Lundi", "Mardi", "Mercredi", "Jeudi", "Vendredi", "Samedi"};

        int[][] ventes = {
            {n, 8, 5, 10, 12, 15},
            {10, 14, 12, 9, 20, 18},
            {15, 10, 8, 12, 14, 22},
            {4, 6, 5, 7, 8, 10},
            {3, 5, 4, 6, 9, 11}
        };

        System.out.println("=== BILAN DES VENTES DE LA SEMAINE ===");
        System.out.println();
        for (int i = 0; i < produits.length; i++) {
            System.out.println("Total vendu (" + produits[i] + ") : " + totalParProduit(ventes, i) + " unites");
        }

        System.out.println();
        for (int j = 0; j < jours.length; j++) {
            System.out.println("Total ventes " + jours[j] + " : " + totalParJour(ventes, j) + " articles");
        }

        int jourMax = meilleurJour(ventes);
        System.out.println();
        System.out.println("Meilleur jour : " + jours[jourMax] + " (" + totalParJour(ventes, jourMax) + " articles vendus)");
        System.out.println("Chiffre d'affaires hebdomadaire : " + chiffreAffaires(ventes, prix) + " F");
    }
}
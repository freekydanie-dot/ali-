package tp_s4s5;

public class pratique {
	
	static int recette(int[] ventes) {
	    int total = 0;
	    for (int vente : ventes) {
	        total += vente;
	    }
	    return total;
	}
	
	static boolean objectif(int recette) {
	    return recette >= 3000;
	}
		 public static void main(String[] args) {
			    int[] lundi = {850, 1200, 600, 1500}; 
			    
			    int totalLundi = recette(lundi);
			    boolean atteint = objectif(totalLundi);
			    
			    System.out.println("Recette du lundi : " + totalLundi);
			    System.out.println("Objectif atteint : " + atteint);
		
   }

}

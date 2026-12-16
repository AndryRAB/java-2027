public class GestionProcedurale {
    static String[] matricules = new String[100];
    static String[] noms = new String[100];
    static double[] moyennes = new double[100];
    static int nb = 0;

    static void ajouter(String matricule, String nom, double moyenne) {
        matricules[nb] = matricule;
        noms[nb] = nom;
        moyennes[nb] = moyenne;
        nb++;
    }

    static void afficher(int i) {
        System.out.println(matricules[i] + " - " + noms[i] + " : " + moyennes[i]);
    }

    public static void main(String[] args) {
        ajouter("L2-001", "Rakoto", 13.5);
        ajouter("L2-002", "Rasoa", 8.75);
        java.util.Arrays.sort(moyennes, 0, nb); // "trions par moyenne"
        for (int i = 0; i < nb; i++) {
            afficher(i);
        }
    }
}

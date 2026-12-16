public class Main {
    public static void main(String[] args) {
        Etudiant e1 = new Etudiant("L2-001", "Rakoto");
        Etudiant e2 = new Etudiant("L2-002", "Rasoa");

        e1.ajouterNote(12.0);
        e1.ajouterNote(15.0);
        e2.ajouterNote(8.0);
        e2.ajouterNote(9.5);

        e1.afficher();
        e2.afficher();
    }
}

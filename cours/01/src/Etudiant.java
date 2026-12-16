public class Etudiant {
    String matricule;
    String nom;
    double[] notes;
    int nbNotes;

    Etudiant(String matricule, String nom) {
        this.matricule = matricule;
        this.nom = nom;
        this.notes = new double[20];
        this.nbNotes = 0;
    }

    Etudiant(String matricule) {
        this(matricule, "(nom inconnu)");
    }

    void ajouterNote(double note) {
        if (nbNotes < notes.length) {
            notes[nbNotes] = note;
            nbNotes++;
        }
    }

    double moyenne() {
        if (nbNotes == 0) {
            return 0.0;
        }
        double somme = 0.0;
        for (int i = 0; i < nbNotes; i++) {
            somme += notes[i];
        }
        return somme / nbNotes;
    }

    boolean estAdmis() {
        return moyenne() >= 10.0;
    }

    void afficher() {
        System.out.println(matricule + " - " + nom + " : moyenne " + moyenne()
            + (estAdmis() ? " (admis)" : " (ajourné)"));
    }
}

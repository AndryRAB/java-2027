public class Somme {

    static int somme(int[] t) {
        int s = 0;
        for (int i = 0; i < t.length; i++) {
            s += t[i];
        }
        return s;
    }

    public static void main(String[] args) {
        int[] notes = {12, 15, 9, 14};
        int total = somme(notes);
        System.out.println("Somme : " + total);
        System.out.println("Moyenne : " + (double) total / notes.length);
    }
}

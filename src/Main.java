public class Main {
    public static void main(String[] args) {
        Personne personne1 = new Personne();
        Personne personne2 = new Personne();
        Personne personne3 = new Personne();
        Personne personne4 = new Personne();

        // Affiche (nombreLocal de personne4, nombreInstances total)
        System.out.println("(" + personne4.nombreLocal + "," + Personne.nombreInstances + ")");
    }
}
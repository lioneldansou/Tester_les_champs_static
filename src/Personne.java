public class Personne {
    // compteur static
    public static int nombreInstances;
    // compteur non-static
    public int nombreLocal;

    public Personne() {
        nombreInstances++;
        nombreLocal++;
    }
}
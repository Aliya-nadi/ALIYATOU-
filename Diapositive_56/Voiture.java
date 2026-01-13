
public class Voiture {

    private String nom;
    private int puissance;
    private boolean estDemarree;
    private float vitesse;

    public Voiture(String nom, int puissance, boolean estDemarree, float vitesse) {
        this.nom = nom;
        this.puissance = puissance;
        this.estDemarree = estDemarree;
        this.vitesse = vitesse;
    }

    public void afficher() {
        System.out.printf("Vehicule : %-12s | Puissance : %d CV | Démarrée : %b | Vitesse : %.1f km/h%n",
                nom, puissance, estDemarree, vitesse);
    }

    public int deQuellePuissance() {
        return puissance;
    }

    public void demarre() {
        this.estDemarree = true;
    }

    public void accelere(float p1) {
        this.vitesse += p1;
    }
}

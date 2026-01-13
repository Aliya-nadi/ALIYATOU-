public class VoitureCarburant extends Voiture {
    private String typeCarburant; 

    public VoitureCarburant(String nom, int puissance, boolean estDemarree, float vitesse, String typeCarburant) {
        super(nom, puissance, estDemarree, vitesse);
        this.typeCarburant = typeCarburant;
    }

}
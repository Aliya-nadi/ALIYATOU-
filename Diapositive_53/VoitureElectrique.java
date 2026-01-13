public class VoitureElectrique extends Voiture {
    private String typeChargeur;

    public VoitureElectrique(
        String nom,
        int puissance,
        boolean estDemarree,
        float vitesse,
         String typeChargeur) {

        super(nom, puissance, estDemarree, vitesse);
        this.typeChargeur = typeChargeur;
    }

}
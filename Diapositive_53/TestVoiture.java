
public class TestVoiture {

    public static void main(String[] args) {
        VoitureElectrique maVoitureElectrique = new VoitureElectrique(
                "Tesla Model 3", 7, true, 50.0f, "Type 2"
        );

        VoitureCarburant maVoitureEssence = new VoitureCarburant(
                "Peugeot 208", 5, false, 0.0f, "Sans Plomb 95"
        );

        maVoitureElectrique.afficher();
        maVoitureEssence.afficher();
    }

}

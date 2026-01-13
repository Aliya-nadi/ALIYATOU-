
public class TestVoiture {

    public static void main(String[] args) {
        VoitureElectrique maVoitureElectrique;
        maVoitureElectrique = new VoitureElectrique("VoitureElect", 5, false, 1.0f, "type-c");

        maVoitureElectrique.afficher();
    }
}

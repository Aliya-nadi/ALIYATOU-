public class TestDivision {
    public static void main(String[] args) {
        Division maDiv = new Division(10, 2);
        System.out.printf("avec laa fonction d'instance on a : %.2f", maDiv.diviser());

        double a = Division.diviser(10, 5);
        System.out.printf("aavec la methode de classe   : %.2f", a);
    }
}
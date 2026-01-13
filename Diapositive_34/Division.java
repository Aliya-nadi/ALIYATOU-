
public class Division {
    private double numerateur;
    private double denominateur;

    public Division(double numerateur, double denominateur) {
        this.numerateur = numerateur;
        this.denominateur = denominateur;
    }

    public double diviser() {
        return this.numerateur / this.denominateur;
    }

    public static double diviser(double a, double b) {
        return a / b;
    }
}

public class PointTest {

    public static void main(String[] args) {
        Point p = new Point();
        System.out.println("les coordonnee de p sont:" + "x= " + p.x + " Y = " + p.y);
        p.deplacer(12, 14);
        System.out.println("les nouveaux coordonnee de p sont:" + "x= " + p.x + " Y= " + p.y);

    }
}

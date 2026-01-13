
public class Point {

    double x, y;

    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public Point() {
        x = 0;
        y = 0;
    }

    public Point(Point p) {
        x = p.x;
        y = p.y;
    }

    void deplacer(double dx, double dy) {
        x += dx;
        y += dy;
    }

    void afficher() {
        System.err.println("[ x: " + this.x + "| Y: " + this.y + " ]");
    }

    double distance(Point p) {
        return Math.sqrt((this.x - p.x) * (this.x - p.x)
                + (this.y - p.y) * (this.y - p.y));
    }
}

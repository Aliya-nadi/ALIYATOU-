public class Point {
    double x, y;

    public Point(double a, double b) {
        int n;
        x=a;
        y=b;
    }

    public Point() {
        x=0;
        y=0;
    }
    
    void deplacer(double dx, double dy){
      x+=dx;
      y+=dy;  
    }
}

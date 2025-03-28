public class Circle {
    int radius;
    Point center = new Point();

    public Circle(int newRadius, Point newCenter){
        this.radius = newRadius;
        this.center = newCenter;
    }

    public double area(){
        return radius * radius * Math.PI;
    }

    public double perimeter(){
        return 2 * Math.PI * radius;
    }

    public static boolean intersect(Circle circle1, Circle circle2){
        double distanceBetweenCenters = Math.sqrt (Math.pow(circle1.center.xCoord - circle2.center.xCoord, 2) + Math.pow(circle1.center.yCoord - circle2.center.yCoord, 2));
        return distanceBetweenCenters < (circle1.radius + circle2.radius);
    }

}

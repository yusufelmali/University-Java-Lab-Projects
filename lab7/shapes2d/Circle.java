package shapes2d;

public class Circle {
    public double radius;



    public Circle(double radius){
        this.radius = radius;
    }


    public double area(){
        return radius * radius * Math.PI;
    }



    @Override
    public String toString() {
        return "radius = " + radius;
    }
}

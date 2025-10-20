package shapes2d;

import shapes3d.Cube;
import shapes3d.Cylinder;

public class test {

    public static void main(String[] args) {
        Circle circle1 = new Circle(5);
        Square square1 = new Square(5);
        Cube cube1 = new Cube(5);
        Cylinder cylinder1 = new Cylinder(5,5);

        System.out.println(circle1);
        System.out.println("cylinder1.area() = " + cylinder1.area());
        System.out.println(square1);
        System.out.println("square1.area() = " + square1.area());
        System.out.println(cylinder1);
        System.out.println("cylinder1.area() = " + cylinder1.area());
        System.out.println(cube1);
        System.out.println("cube1.area() = " + cube1.area());
        System.out.println("Cylinder volume =" + cylinder1.volume());
        System.out.println("Cylinder area =" + cylinder1.area());
        System.out.println(cylinder1);
        System.out.println("cube1.volume() = " + cube1.volume());
        System.out.println("cube1.area() = " + cube1.area());
    }
}

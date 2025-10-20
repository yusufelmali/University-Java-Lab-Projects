package shapes;

public class Square extends Shape{
    public double side;

    public Square(double side){
        this.side = side;
    }

    public double area(){
        return  side * side;
    }

}
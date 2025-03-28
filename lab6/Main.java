public class Main {
    public static void main(String[] args) {
        Point myPoint = new Point(2,3);
        Rectangle myRec = new Rectangle(10,5,myPoint);
        int area = myRec.area();
        int perimeter = myRec.perimeter();
        System.out.println("area = " + area + " perimeter = " + perimeter);
        Point [] cornerList = myRec.corners();
        for(int i = 0; i < 4; i++){
            Point cornerPoint = cornerList[i];
            System.out.println("xCoord = " + cornerPoint.xCoord + " yCoord = " + cornerPoint.yCoord);
        }

        Circle myFirstCircle = new Circle(10, new Point(4,4));
        Circle mySecondCircle = new Circle(4, new Point(5,5));
        System.out.println("Area of first Circle = " + myFirstCircle.area());
        System.out.println("Perimeter of first Circle = " + myFirstCircle.perimeter());
        System.out.println(Circle.intersect(myFirstCircle,mySecondCircle));

    }
}

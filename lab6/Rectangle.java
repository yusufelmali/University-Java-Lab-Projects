public class Rectangle {
    int SideA, SideB;
    Point topLeft = new Point();
    public Rectangle(int newSideA, int newSideB, Point newTopLeft){
        this.SideA = newSideA;
        this.SideB = newSideB;
        this.topLeft = newTopLeft;
    }

    public int area(){
        return SideA * SideB;
    }

    public int perimeter(){
        return 2 * (SideA + SideB);
    }

    public Point[] corners(){
        Point topRight = new Point(topLeft.xCoord + SideA, topLeft.yCoord);
        Point bottomLeft = new Point(topLeft.xCoord,topLeft.yCoord - SideB);
        Point bottomRight = new Point(topLeft.xCoord + SideA, topLeft.yCoord - SideB);
         Point[] PointArray = {topLeft, topRight, bottomRight, bottomLeft};
         return PointArray;
    }


}

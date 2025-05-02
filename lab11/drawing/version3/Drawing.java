package drawing.version3;

import java.util.ArrayList;

import shapes.Circle;
import shapes.Rectangle;
import shapes.Shape;

public class Drawing {
	
	private ArrayList<Shape> Shapes = new ArrayList<Shape>();
	public double calculateTotalArea(){
		double totalArea = 0;

		for (Shape s : Shapes){
			totalArea += s.area();
		}

		return totalArea;
	}
	
	public void addShape(Shape s) {
		Shapes.add(s);
	}
}

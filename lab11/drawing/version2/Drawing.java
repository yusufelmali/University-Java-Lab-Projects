package drawing.version2;

import java.awt.*;
import java.util.ArrayList;

import shapes.Circle;
import shapes.Rectangle;
import shapes.Square;

public class Drawing {
	

	private ArrayList<Object> allShapes = new ArrayList<Object>();
	
	public double calculateTotalArea(){
		double totalArea = 0;

		for (Object shape : allShapes){
			if(shape instanceof Rectangle){
				Rectangle r = (Rectangle) shape;
				totalArea += r.area();

			}
		}

		for (Object shape : allShapes){
			if(shape instanceof Circle){
				totalArea += ((Circle) shape).area();

			}
		}

		for (Object shape : allShapes){
			if(shape instanceof Square){
				Square s = (Square) shape;
				totalArea += s.area();

			}
		}

		return totalArea;
	}

	public void addShape(Object shape){
		allShapes.add(shape);
	}


}

package org.singsurf.asciiart.visitors;

import org.singsurf.asciiart.CompoundShape;
import org.singsurf.asciiart.Drawable;
import org.singsurf.asciiart.GeometricShape;
import org.singsurf.asciiart.ShapeVisitor;
import org.singsurf.asciiart.Visitable;

public class BoundFinder implements ShapeVisitor<Object,org.singsurf.asciiart.visitors.BoundFinder.Box> {

	public static record Box (
		int minX,
		int minY,
		int maxX,
		int maxY) {}

	public Box findBounds(Drawable d) {
		Visitable v = (Visitable) d;
		return v.accept(this, new Object());
	}
	
	@Override
	public Box visit(GeometricShape shape, Object data) {
		int shapeMinX = shape.getPosX();
		int shapeMinY = shape.getPosY();
		int shapeMaxX = shape.getPosX() + shape.getWidth();
		int shapeMaxY = shape.getPosY() + shape.getHeight();
		return new Box(shapeMinX, shapeMinY, shapeMaxX, shapeMaxY);
	}

	@Override
	public Box visit(CompoundShape compoundShape, Object data) {
		int shapeMinX = Integer.MAX_VALUE;
		int shapeMinY = Integer.MAX_VALUE;
		int shapeMaxX = Integer.MIN_VALUE;
		int shapeMaxY = Integer.MIN_VALUE;
		for(Drawable d : compoundShape.children()) {			
			Visitable v = (Visitable) d;
			Box result = v.accept(this, data);
			if(result.minX < shapeMinX) shapeMinX = result.minX;
			if(result.minY < shapeMinY) shapeMinY = result.minY;
			if(result.maxX > shapeMaxX) shapeMaxX = result.maxX;
			if(result.maxY > shapeMaxY) shapeMaxY = result.maxY;			
		}
		return new Box(shapeMinX, shapeMinY, shapeMaxX, shapeMaxY);
	};
		
		
}

package org.singsurf.asciiart.visitors;

import org.singsurf.asciiart.CompoundShape;
import org.singsurf.asciiart.Drawable;
import org.singsurf.asciiart.GeometricShape;
import org.singsurf.asciiart.ShapeVisitor;
import org.singsurf.asciiart.Visitable;

public class BoundChecker implements ShapeVisitor<org.singsurf.asciiart.visitors.BoundChecker.Box, Boolean> {

	static record Box (
		int minX,
		int minY,
		int maxX,
		int maxY) {}

	public Boolean checkBounds(Drawable d, int minX,
			int minY,
			int maxX,
			int maxY) {
		Visitable v = (Visitable) d;
		return v.accept(this, new Box(minX,minY,maxX,maxY));
	}
	
	@Override
	public Boolean visit(GeometricShape shape, Box box) {
		int shapeMinX = shape.getPosX();
		int shapeMinY = shape.getPosY();
		int shapeMaxX = shape.getPosX() + shape.getWidth();
		int shapeMaxY = shape.getPosY() + shape.getHeight();
		if(shapeMinX < box.minX || shapeMinY < box.minY ||
		   shapeMaxX > box.maxX || shapeMaxY > box.maxY) {
			return false;
		}
		return true;
	}

	@Override
	public Boolean visit(CompoundShape compoundShape, Box box) {
		for(Drawable d : compoundShape.children()) {			
			Visitable v = (Visitable) d;
			Boolean result = v.accept(this, box);
			if(!result) {
				return false;
			}
		}
		return true;
	};
		
		
}

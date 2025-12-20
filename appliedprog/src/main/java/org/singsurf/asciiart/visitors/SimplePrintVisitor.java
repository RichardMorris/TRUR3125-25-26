package org.singsurf.asciiart.visitors;

import org.singsurf.asciiart.CompoundShape;
import org.singsurf.asciiart.Drawable;
import org.singsurf.asciiart.GeometricShape;
import org.singsurf.asciiart.ShapeVisitor;
import org.singsurf.asciiart.Visitable;

/**
 * A simple visitor that prints out shape information to the console.
 * This version just uses toString methods, and does not attempt indentation.
 * 
 * The data parameter is not used.
 */
public class SimplePrintVisitor implements ShapeVisitor<Object,Object> {

	public void print(Drawable d) {
		Visitable v = (Visitable) d;
		v.accept(this,0);
	}
	
	@Override
	public Object visit(GeometricShape shape,Object data) {
		System.out.println(shape.toString() );
		return null;
	}
	
	@Override
	public Object visit(CompoundShape compoundShape,Object data) {
		System.out.println(compoundShape);
		for(Drawable d : compoundShape.children()) {			
			Visitable v = (Visitable) d;
			v.accept(this, data);
		}
		return null;
	}
}

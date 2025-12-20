package org.singsurf.asciiart.visitors;

import org.singsurf.asciiart.CompoundShape;
import org.singsurf.asciiart.Drawable;
import org.singsurf.asciiart.GeometricShape;
import org.singsurf.asciiart.ShapeVisitor;
import org.singsurf.asciiart.Visitable;

/**
 * This visitor prints the structure of shapes with indentation, but no commas.
 * The depth parameter is used to track the current depth for indentation.
 */
public class IndentedPrintVisitor implements ShapeVisitor<Integer,Object> {

	public void print(Drawable d) {
		Visitable v = (Visitable) d;
		v.accept(this,0);
	}
	
	@Override
	public Object visit(GeometricShape shape,Integer depth) {
		System.out.print(" ".repeat(depth));
		System.out.println(shape.toString() );
		return null;
	}
	
	@Override
	public Object visit(CompoundShape compoundShape,Integer depth) {
		System.out.print(" ".repeat(depth));
		System.out.println("{"+ compoundShape.getType() + ": [");
		for(Drawable d : compoundShape.children()) {
			Visitable v = (Visitable) d;
			v.accept(this, depth+1);
		}
		System.out.print(" ".repeat(depth));
		System.out.println("]}");
		return null;
	}
}

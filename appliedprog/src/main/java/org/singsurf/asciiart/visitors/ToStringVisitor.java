package org.singsurf.asciiart.visitors;

import org.singsurf.asciiart.CompoundShape;
import org.singsurf.asciiart.Drawable;
import org.singsurf.asciiart.GeometricShape;
import org.singsurf.asciiart.ShapeVisitor;
import org.singsurf.asciiart.Visitable;

/**
 * A visitor that creates a string representation of shapes.
 * It handles indentation for nested compound shapes.
 */
public class ToStringVisitor implements ShapeVisitor<Integer,String> {

	public void print(Drawable d) {
		Visitable v = (Visitable) d;
		v.accept(this,0);
	}
	
	@Override
	public String visit(GeometricShape shape,Integer data) {
		return shape.toString();
	}
	
	@Override
	public String visit(CompoundShape compoundShape,Integer depth) {
		StringBuilder sb = new StringBuilder();
		sb.append(" ".repeat(depth));
		sb.append(compoundShape).append("\n");
		for(Drawable d : compoundShape.children()) {			
			Visitable v = (Visitable) d;
			sb.append(v.accept(this, depth+1));
		}
		return sb.toString();
	}
}

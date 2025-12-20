package org.singsurf.asciiart.visitors;

import org.singsurf.asciiart.CompoundShape;
import org.singsurf.asciiart.Drawable;
import org.singsurf.asciiart.GeometricShape;
import org.singsurf.asciiart.ShapeVisitor;
import org.singsurf.asciiart.Visitable;

/**
 * A visitor that prints the shape structure with commas between elements.
 * A custom Context class is used to track depth and whether the current element is the last in its collection.
 */

public class PrintVisitorWithCommas implements ShapeVisitor<org.singsurf.asciiart.visitors.PrintVisitorWithCommas.Context,Object> {

	static class Context {
		int depth;
		boolean isLast;

		public Context(int depth, boolean isLast) {
			this.depth = depth;
			this.isLast = isLast;
		}
	}
	public void print(Drawable d) {
		Visitable v = (Visitable) d;
		v.accept(this,new Context(0,true));
	}
	
	@Override
	public Object visit(GeometricShape shape,Context cont) {
		System.out.print(" ".repeat(cont.depth));
		System.out.println(shape.toString() + (cont.isLast ? "" : ","));
		return null;
	}
	
	@Override
	public Object visit(CompoundShape compoundShape,Context cont) {
		System.out.print(" ".repeat(cont.depth));
		System.out.println("{"+ compoundShape.getType() + ": [");
		int count = 0;
		int size = compoundShape.size();

		for(Drawable d : compoundShape.children()) {			
			Visitable v = (Visitable) d;
			v.accept(this,new Context(cont.depth+1,count == size - 1));
			count++;
		}
		System.out.print(" ".repeat(cont.depth));
		System.out.println("]}"  + (cont.isLast ? "" : ","));
		return null;
	}
}

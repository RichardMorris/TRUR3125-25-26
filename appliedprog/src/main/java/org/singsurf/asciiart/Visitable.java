package org.singsurf.asciiart;

/**
 * Visitable interface for shapes.
 * Each shape must implement an accept method to accept a visitor.
 * The standard implementation is
 * {@snippet :
 * 	@Override
	public <D, R> R accept(ShapeVisitor<D, R> visitor, D data) {
		return visitor.visit(this,data);
	}
 * }
 */
public sealed interface Visitable extends Drawable  permits GeometricShape, CompoundShape {
	/**
	 * Accept a visitor. This is a {@link https://docs.oracle.com/javase/tutorial/extra/generics/methods.html generic method},
	 * that allows different types of data parameters and return types.
	 * 
	 * @param <D> the type of the data parameter
	 * @param <R> the return type of the visitor
	 * @param visitor the visitor
	 * @param data the data parameter
	 * @return the result of the visit
	 */
	public <D,R> R accept(ShapeVisitor<D,R> visitor, D data);
}

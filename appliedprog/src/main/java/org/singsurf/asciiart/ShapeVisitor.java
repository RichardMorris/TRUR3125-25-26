package org.singsurf.asciiart;

/**
 * Visitor interface for classes that can interrogate different Shape types.
 * 
 * This is a <a href="https://docs.oracle.com/javase/tutorial/extra/generics/simple.html">generic interface</a>,
 * implementations must specify the types for the data parameter and return type.
 * For example a visitor that counts the number of elements in a shape tree could be defined as
 * {@code TreeCounter implements ShapeVisitor<Object,Integer>}, indicating
 * that it does not use the data parameter (Object), and returns an Integer.
 * 
 * @param <D> the type of the data parameter
 * @param <R> the return type of the visit methods
 */
public interface ShapeVisitor<D,R> {
	/**
	 * Visit a GeometricShape, leaf node in the shape tree.
	 * 
	 * @param shape the shape to visit
	 * @param data the data parameter
	 * @return the result of the visit
	 */
	public R visit(GeometricShape shape, D data);
	/**
	 * Visit a CompoundShape, internal node in the shape tree.
	 * 
	 * @param compoundShape the compound shape to visit
	 * @param data the data parameter
	 * @return the result of the visit
	 */
	public R visit(CompoundShape compoundShape, D data);
	

}

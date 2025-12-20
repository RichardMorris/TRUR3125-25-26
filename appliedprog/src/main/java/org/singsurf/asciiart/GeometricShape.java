package org.singsurf.asciiart;

import java.awt.Color;
import java.util.Map;
import java.util.Optional;

/**
 * Defines leaf nodes in the shape hierarchy, and the common API for all shapes.
 */
public non-sealed interface GeometricShape extends Visitable {
	/**
	 * Get the X position of the top-left corner of the box surrounding the shape.
	 * @return X position
	 */
	public int getPosX();
	/**
	 * Get the Y position of the top-left corner of the box surrounding the shape.
	 * @return Y position
	 */
	public int getPosY();
	/**
	 * Get the width of the box surrounding the shape.
	 * @return width
	 */
	public int getWidth();
	/**
	 * Get the height of the box surrounding the shape.
	 * @return height
	 */
	public int getHeight();
	/**
	 * Get the area of the shape, i.e. number of pixels plotted
	 * @return
	 */
	public int getArea();
	/**
	 * Get the type of the shape, e.g. "Circle", "Rectangle"
	 * @return type
	 */
	public String getType();
	/**
	 * Get the colour used to draw the shape
	 * @return colour
	 */
	public Optional<Color> getColor();
	/**
	 * Get the string rep used to draw the shape
	 * @return colour
	 */
	public Optional<String> getColorName();
	/**
	 * Get the character/symbol used to draw the shape
	 * @return symbol or null if no unique symbol
	 */
	public Optional<Character> getSymbol();
	
	/**
	 * Get a map of additional properties of the shape
	 * @return map of properties
	 */
	public Map<String,String> getProperties();
	
}

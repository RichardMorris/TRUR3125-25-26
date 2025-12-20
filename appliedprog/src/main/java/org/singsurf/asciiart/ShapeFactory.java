package org.singsurf.asciiart;

import java.awt.Color;

import org.singsurf.asciiart.shapes.Container;

public interface ShapeFactory {

    /**
     * Create a square, at a particular point
     * 
     * @param size size of the square
     * @param x X position of the square
     * @param y Y position of the square
     * @return A Drawable representing a square
     */
    public Drawable makeSquare(int size, int x, int y);

	/**
	 * Create a square with specified size, position, character and colour.
	 * @param size Size of the square
	 * @param x X position
	 * @param y Y position
	 * @param ch Character to use for the square
	 * @param c Colour of the square
	 * @return The created coloured square
	 */
    Drawable makeSquare(int size, int x, int y, Character ch, Color c);

	Drawable makeText(int x, int y, String text, Color c);
	
	Drawable makeTriangle(int x, int y, int size, Character symbol, Color c, String orientation);

	Drawable makeCircle(int x, int y, int size, Character symbol, Color c);

    public Container makeContainer();

}
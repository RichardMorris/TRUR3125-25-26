package org.singsurf.asciiart;

import java.awt.Color;

public interface ShapeFactory {
    /**
     * Defines the method for creating squares.
     * 
     * @param size size of the square
     * @return A Drawable representing a square
     */
    public Square makeSquare(int size);

    /**
     * Create a square, at a particualar point
     * 
     * @param size size of the square
     * @param x X position of the square
     * @param y Y position of the square
     * @return A Drawable representing a square
     */
    public Square makeSquare(int size, int x, int y);

    public Container makeContainer();

	/**
	 * Create a square with specified size, position, character and colour.
	 * @param size Size of the square
	 * @param x X position
	 * @param y Y position
	 * @param ch Character to use for the square
	 * @param c Colour of the square
	 * @return The created coloured square
	 */
	Square makeSquare(int size, int x, int y, Character ch, Color c);

	Drawable makeText(int x, int y, String text, Color c);
	
	Drawable makeTriangle(int x, int y, int size, Character symbol, Color c, String orientation);

	Drawable makeCircle(int x, int y, int size, Character symbol, Color c);

}
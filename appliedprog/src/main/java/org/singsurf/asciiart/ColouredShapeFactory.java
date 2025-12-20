package org.singsurf.asciiart;

import java.awt.Color;

import org.singsurf.asciiart.shapes.ColouredCircle;
import org.singsurf.asciiart.shapes.ColouredSquare;
import org.singsurf.asciiart.shapes.ColouredText;
import org.singsurf.asciiart.shapes.ColouredTriangle;
import org.singsurf.asciiart.shapes.Container;

public class ColouredShapeFactory implements ShapeFactory {

	@Override
	public Drawable makeSquare(int size, int x, int y) {
		return new ColouredSquare(size, x, y, '*', java.awt.Color.BLACK);
	}

	/**
	 * Create a square with specified size, position, character and colour.
	 * @param size Size of the square
	 * @param x X position
	 * @param y Y position
	 * @param ch Character to use for the square
	 * @param c Colour of the square
	 * @return The created coloured square
	 */
	@Override
	public Drawable makeSquare(int size, int x, int y, Character ch, Color c) {
		return new ColouredSquare(size, x, y, ch, c);
	}

	@Override
	public Container makeContainer() {
		return new Container();
	}

	@Override
	public Drawable makeText(int x, int y, String text, Color c) {
         return new ColouredText(x,y,text,c);
	}

	@Override
	public Drawable makeTriangle(int x, int y, int size, Character symbol, Color c, String orientation) {
		Container cont = new Container();
		switch(orientation) {
		case "NE":
		case "NW":
		case "SE":
		case "SW":
			return new ColouredTriangle(x, y, size, symbol, c, ColouredTriangle.Orientation.valueOf(orientation));
		case "N":
			cont.add(new ColouredTriangle(x, y, size, symbol, c, ColouredTriangle.Orientation.SE));
			cont.add(new ColouredTriangle(x + size, y+1, size-1, symbol, c, ColouredTriangle.Orientation.SW));
			return cont;
		case "E":
			cont.add(new ColouredTriangle(x, y, size, symbol, c, ColouredTriangle.Orientation.SW));
			cont.add(new ColouredTriangle(x, y + size, size-1, symbol, c, ColouredTriangle.Orientation.NW));
			return cont;
		case "S":
			cont.add(new ColouredTriangle(x, y, size, symbol, c, ColouredTriangle.Orientation.NE));
			cont.add(new ColouredTriangle(x + size, y, size-1, symbol, c, ColouredTriangle.Orientation.NW));
			return cont;
		case "W":
			cont.add(new ColouredTriangle(x, y, size, symbol, c, ColouredTriangle.Orientation.SE));
			cont.add(new ColouredTriangle(x+1, y + size, size -1, symbol, c, ColouredTriangle.Orientation.NE));
			return cont;
		default:
			return null;
		}
	}
	
	@Override
	public Drawable makeCircle(int x, int y, int size, Character symbol, Color c) {
		return new ColouredCircle(x, y, size, symbol, c);
	}

}

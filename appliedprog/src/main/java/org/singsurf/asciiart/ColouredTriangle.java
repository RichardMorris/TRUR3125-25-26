package org.singsurf.asciiart;

import java.awt.Color;

/**
 * A coloured square, positioned at (x,y) with size and a coloured pixel.
 */

public class ColouredTriangle implements Drawable {
	/** The coloured pixel used to draw the square.
	 * All pixels in the square have the same colour and character.
	 */
	ColouredGlyph pix;
	public enum Orientation {
		NE, NW, SE, SW
	}
	int x;
	int y;
	int size;
	Orientation orient;
	public ColouredTriangle(int x, int y,int size, Character symbol, Color c, Orientation o) {
		this.x = x;
		this.y = y;
		this.size = size;
		pix = new ColouredGlyph(symbol,c);
		orient = o;
	}

	/**
	 * NE
	 * ++++
	 *  +++
	 *   ++
	 *    +
	 * NW
	 * ++++
	 * +++
	 * ++
	 * +  
	 */
	
	@Override
	public void draw(Renderer r) {
		for(int row=0; row<size; ++row) {
			for(int col=0; col<=row; ++col) {
				switch(orient) {
				case NE:
					r.plot(x + size - 1 - col, y + size - 1 - row, pix);
					break;
				case NW:	
					r.plot(x + col, y + size - 1 - row, pix);
					break;
				case SE:
					r.plot(x + size - 1 - col, y + row, pix);
					break;
				case SW:
					r.plot(x + col, y + row, pix);
					break;
				}
			}
		}
	}

	@Override
	public String toString() {
		return "{\"ColouredTriangle\": {"
				+ "\"x\": " + x + ","
				+ " \"y\": " + y + ","
				+ " \"size\": " + size + ","
				+ " \"char\": \"" + pix.getCharacter() + "\","
				+ " \"colour\": \"" + pix.getColourName() + "\","
				+ " \"dir\": \"" + orient.name() + "\"}}";
	}

	
}

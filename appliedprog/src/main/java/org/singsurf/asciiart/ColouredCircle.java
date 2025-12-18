package org.singsurf.asciiart;

import java.awt.Color;

/**
 * A coloured square, positioned at (x,y) with size and a coloured pixel.
 */

public class ColouredCircle implements Drawable {
	/** The coloured pixel used to draw the square.
	 * All pixels in the square have the same colour and character.
	 */
	ColouredGlyph pix;
	int x;
	int y;
	int size;
	public ColouredCircle(int x, int y,int size, Character symbol, Color c) {
		this.x = x;
		this.y = y;
		this.size = size;
		pix = new ColouredGlyph(symbol,c);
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
		double cenx = size/2.0;
		double ceny = size/2.0;
		
		for(int row=0; row<size; ++row) {
			for(int col=0; col<=size; ++col) {
				double dx = col - cenx+0.5;
				double dy = row - ceny+0.5;
				double dist = Math.sqrt(dx*dx + dy*dy);
				if(dist <= size/2.0) {
					r.plot(x+col, y+row, pix);
				}
			}
		}
	}

	@Override
	public String toString() {
		return "{\"ColouredCircle\": {"
				+ "\"x\": " + x + ","
				+ " \"y\": " + y + ","
				+ " \"size\": " + size + ","
				+ " \"char\": \"" + pix.getCharacter() + "\","
				+ " \"colour\": \"" + pix.getColourName() + "\"}}";
	}

	
}

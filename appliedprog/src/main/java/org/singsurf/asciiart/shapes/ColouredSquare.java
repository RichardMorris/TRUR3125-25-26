package org.singsurf.asciiart.shapes;

import java.awt.Color;
import java.util.Collections;
import java.util.Map;

import org.singsurf.asciiart.Renderer;

/**
 * A coloured square, positioned at (x,y) with size and a coloured pixel.
 */

public class ColouredSquare extends AbstractShape {
	int size;
	/** The coloured pixel used to draw the square.
	 * All pixels in the square have the same colour and character.
	 */
	public ColouredSquare(int n, int x, int y, Character symbol, Color c) {
		super(x, y, n, n, new ColouredGlyph(symbol,c));
		this.size = n;
	}

	@Override
	public void draw(Renderer r) {
        for(int row=0; row<size; ++row) {
            for(int col=0; col<size; ++col) {
                r.plot(x+col, y+row, pix);
            }
        }
	}

	@Override
	public String toString() {
		return "{\"ColouredSquare\": {"
				+ "\"x\": " + x + ","
				+ " \"y\": " + y + ","
				+ " \"size\": " + size + ","
				+ " \"char\": \"" + pix.getCharacter() + "\","
				+ " \"colour\": \"" + pix.getColourName() + "\"}}";
	}

	@Override
	public int getArea() {
		return size * size;
	}

	@Override
	public String getType() {
		return "Square";
	}
	
	@Override
	public Map<String, String> getProperties() {
		return Collections.singletonMap("size", String.valueOf(size));
	}


}

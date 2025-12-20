package org.singsurf.asciiart.shapes;

import java.awt.Color;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import org.singsurf.asciiart.Renderer;

/**
 * A coloured square, positioned at (x,y) with size and a coloured pixel.
 */

public class ColouredTriangle extends AbstractShape {
	/** The coloured pixel used to draw the square.
	 * All pixels in the square have the same colour and character.
	 */
	public enum Orientation {
		NE, NW, SE, SW
	}
	int size;
	Orientation orient;
	public ColouredTriangle(int x, int y,int size, Character symbol, Color c, Orientation o) {
		super(x, y, size, size, new ColouredGlyph(symbol,c));
		this.size = size;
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

	@Override
	public int getArea() {
		return (size * (size+1)) / 2;
	}

	@Override
	public String getType() {
		return "Triangle";
	}
	
	@Override
	public Map<String, String> getProperties() {
		Map<String, String> res = new HashMap<>(2);
		res.put("size", String.valueOf(size));
		res.put("orientation", orient.name());
		return Collections.unmodifiableMap(res);
	}

	
}

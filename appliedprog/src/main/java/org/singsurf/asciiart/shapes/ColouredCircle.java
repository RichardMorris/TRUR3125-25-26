package org.singsurf.asciiart.shapes;

import java.awt.Color;
import java.util.Collections;
import java.util.Map;

import org.singsurf.asciiart.Renderer;

/**
 * A coloured square, positioned at (x,y) with size and a coloured pixel.
 */

public class ColouredCircle extends AbstractShape  {

	int size;
	int area = -1;
	public ColouredCircle(int x, int y,int size, Character symbol, Color c) {
		super(x, y, size, size, new ColouredGlyph(symbol,c));
		this.size = size;
	}
	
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

	/**
	 * Calculate area of circle by counting pixels inside it.
	 * This uses lazy evaluation and caches the result, so it is only needs to be calculated once.
	 */
	@Override
	public int getArea() {
		if(area < 0) {
			area = 0;
			double cenx = size/2.0;
			double ceny = size/2.0;
			
			for(int row=0; row<size; ++row) {
				for(int col=0; col<=size; ++col) {
					double dx = col - cenx+0.5;
					double dy = row - ceny+0.5;
					double dist = Math.sqrt(dx*dx + dy*dy);
					if(dist <= size/2.0) {
						++area;
					}
				}
			}

		}
		return area;
	}

	@Override
	public String getType() {
		return "Circle";
	}

	@Override
	public Map<String, String> getProperties() {
		return Collections.singletonMap("size", String.valueOf(size));
	}


}

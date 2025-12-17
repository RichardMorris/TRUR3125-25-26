package org.singsurf.asciiart;

import java.awt.Color;

public class ColouredText implements Drawable {
	final String text;
	final Color color;
	final int x;
	final int y;
	ColouredGlyph[] glyphs;
	
	public ColouredText(int x, int y, String text, Color c) {
		this.x = x;
		this.y = y;
		this.text = text;
		this.color = c;
		this.glyphs = new ColouredGlyph[text.length()];
		for(int i=0;i<text.length();i++) {
			glyphs[i] = new ColouredGlyph(text.charAt(i), color);
		}
	}

	@Override
	public void draw(Renderer r) {
		int pos = x;
		for(var g : glyphs) {
			r.plot(pos++, y, g);
		}
	}

}

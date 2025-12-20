package org.singsurf.asciiart.shapes;

import java.awt.Color;

/**
 * A coloured glyph with a character representation.
 */
public class ColouredGlyph implements Glyph {
	Character ch;
	Color c;
	
	public ColouredGlyph(Character ch, Color c) {
		super();
		this.ch = ch;
		this.c = c;
	}

	@Override
	public Character getCharacter() {
		return ch;
	}
	
	public Color getColour() {
		return c;
	}
	
	public String getColourName() {
		return colourName(c);
	}

	private static String colourName(Color c1) {
		if(c1.equals(Color.BLACK)) return "BLACK";
		if(c1.equals(Color.BLUE)) return "BLUE";
		if(c1.equals(Color.CYAN)) return "CYAN";
		if(c1.equals(Color.DARK_GRAY)) return "DARK_GRAY";
		if(c1.equals(Color.GRAY)) return "GRAY";
		if(c1.equals(Color.GREEN)) return "GREEN";
		if(c1.equals(Color.LIGHT_GRAY)) return "LIGHT_GRAY";
		if(c1.equals(Color.MAGENTA)) return "MAGENTA";
		if(c1.equals(Color.ORANGE)) return "ORANGE";
		if(c1.equals(Color.PINK)) return "PINK";
		if(c1.equals(Color.RED)) return "RED";
		if(c1.equals(Color.WHITE)) return "WHITE";
		if(c1.equals(Color.YELLOW)) return "YELLOW";
		return c1.toString();
	}
	@Override
	public String toString() {
		return "{\"ColouredGlyph\": {\"char\": \"" + ch + "\", \"colour\": \"" + colourName(c) + "\"}}";
	}

}

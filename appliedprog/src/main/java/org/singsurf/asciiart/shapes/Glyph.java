package org.singsurf.asciiart.shapes;

/** 
 * A pixel with a character representation.
 * Implementing classes may add colour or other information.
 */
public interface Glyph {
	/**
	 * Get the character representation of this pixel.
	 */
	Character getCharacter();
}

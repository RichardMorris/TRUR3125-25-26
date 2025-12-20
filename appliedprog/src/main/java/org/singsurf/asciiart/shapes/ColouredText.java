package org.singsurf.asciiart.shapes;

import java.awt.Color;
import java.util.Collections;
import java.util.Map;
import java.util.Optional;

import org.singsurf.asciiart.Renderer;

public class ColouredText extends AbstractShape {
	final String text;
	final Color color;
	ColouredGlyph[] glyphs;
	
	public ColouredText(int x, int y, String text, Color c) {
		super(x, y, text.length(), 1, null);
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
	
	@Override
	public String toString() {
		String s = glyphs.length > 1 
				? glyphs[0].getColourName() 
				: (new ColouredGlyph('Q', color)).getColourName();
		return "{\"ColouredText\": {"
				+ "\"x\": " + x + ","
				+ " \"y\": " + y + ","
				+ " \"text\": \"" + text + "\","
				+ " \"colour\": \"" + 
				s + "\"}}";
	}

	@Override
	public int getArea() {
		return width * height;
	}

	@Override
	public String getType() {
		return "Text";
	}

	@Override
	public Optional<Color> getColor() {
		return color == null ? Optional.empty() : Optional.of(color);
	}

	public String getText() {
		return text;
	}

	@Override
	public Map<String, String> getProperties() {

		return Collections.singletonMap("text", text);
	}



}

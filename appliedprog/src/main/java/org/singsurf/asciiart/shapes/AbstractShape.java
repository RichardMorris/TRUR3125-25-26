package org.singsurf.asciiart.shapes;

import java.awt.Color;
import java.util.Collections;
import java.util.Map;
import java.util.Optional;

import org.singsurf.asciiart.GeometricShape;
import org.singsurf.asciiart.ShapeVisitor;

public abstract class AbstractShape implements GeometricShape {
	int x;
	int y;
	int width;
	int height;
	ColouredGlyph pix;
	
	
	
	public AbstractShape(int x, int y, int width, int height, ColouredGlyph pix) {
		super();
		this.x = x;
		this.y = y;
		this.width = width;
		this.height = height;
		this.pix = pix;
	}

	@Override
	public int getPosX() {
		return x;
	}

	@Override
	public int getPosY() {
		return y;
	}

	@Override
	public int getWidth() {
		return width;
	}

	@Override
	public int getHeight() {
		return height;
	}

	@Override
	public Optional<Color> getColor() {
		if(pix != null) {
			return Optional.of(pix.getColour());
		}
		else
			return Optional.empty();
	}
	
	

	@Override
	public Optional<String> getColorName() {
		if(pix != null) {
			return Optional.of(pix.getColourName());
		}
		else
			return Optional.empty();
	}

	@Override
	public Optional<Character> getSymbol() {
		if(pix != null) {
			return Optional.of(pix.getCharacter());
		}
		else
			return Optional.empty();
	}

	@Override
	public <D, R> R accept(ShapeVisitor<D, R> visitor, D data) {
		return visitor.visit(this,data);
	}

	@Override
	public Map<String, String> getProperties() {
		return Collections.emptyMap();
	}

}

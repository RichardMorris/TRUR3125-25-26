
package org.singsurf.asciiart;

import java.awt.Color;

/**
 * A standard version of the shape factory creating normal Squares.
 */
public class StandardShapeFactory implements ShapeFactory {

    @Override
    public Square makeSquare(int size) {
        return new Square(size);
    }

    @Override
    public PositionedSquare makeSquare(int size,int x,int y) {
        return new PositionedSquare(size,x,y);
    }
    @Override
    public Container makeContainer() {
        return new Container();
    }

	@Override
	public Square makeSquare(int size, int x, int y, Character ch, Color c) {
        return new PositionedSquare(size,x,y);
	}

	@Override
	public Drawable makeText(int x, int y, String text, Color c) {
        return new ColouredText(x,y,text,c);
	}

	@Override
	public Drawable makeTriangle(int x, int y, int size, Character symbol, Color c, String orientation) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Drawable makeCircle(int x, int y, int size, Character symbol, Color c) {
		// TODO Auto-generated method stub
		return null;
	}

}

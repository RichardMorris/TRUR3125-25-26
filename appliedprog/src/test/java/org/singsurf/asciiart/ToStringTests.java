package org.singsurf.asciiart;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Iterator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.singsurf.asciiart.shapes.ColouredGlyph;
import org.singsurf.asciiart.shapes.Container;

public class ToStringTests {

	private ColouredShapeFactory shapeFac;

	@BeforeEach
	public void setUp() throws Exception {
		this.shapeFac = new ColouredShapeFactory();
	}

	@Test
	public void testColouredGlyph() {

		ColouredGlyph cg = new ColouredGlyph('X', java.awt.Color.RED);
		String expected = """				
				{"ColouredGlyph": {"char": "X", "colour": "RED"}}""";
		assertEquals(expected, cg.toString());
	}

	@Test
	public void testCircle() {

		Drawable c = shapeFac.makeCircle(10, 15, 5, 'O', java.awt.Color.BLUE);
		String expected = """				
				{"ColouredCircle": {"x": 10, "y": 15, "size": 5, "char": "O", "colour": "BLUE"}}""";
		assertEquals(expected, c.toString());
	}

	@Test
	public void testSquare() {

		Drawable c = shapeFac.makeSquare(10, 15, 5, 'O', java.awt.Color.MAGENTA);
		String expected = """				
				{"ColouredSquare": {"x": 15, "y": 5, "size": 10, "char": "O", "colour": "MAGENTA"}}""";
		assertEquals(expected, c.toString());
	}

	@Test
	public void testTriangle() {

		Drawable c = shapeFac.makeTriangle(10, 15, 5, 'O', java.awt.Color.MAGENTA,"NE");
		String expected = """				
				{"ColouredTriangle": {"x": 10, "y": 15, "size": 5, "char": "O", "colour": "MAGENTA", "dir": "NE"}}""";
		assertEquals(expected, c.toString());
	}

	@Test
	public void testText() {

		Drawable c = shapeFac.makeText(10, 15, "Hello", java.awt.Color.CYAN);
		String expected = """				
				{"ColouredText": {"x": 10, "y": 15, "text": "Hello", "colour": "CYAN"}}""";
		assertEquals(expected, c.toString());
	}


	@Test
	public void testContiner() {

		Drawable c1 = shapeFac.makeTriangle(10, 15, 5, 'O', java.awt.Color.MAGENTA,"NE");
		Drawable c2 = shapeFac.makeSquare(10, 15, 5, 'O', java.awt.Color.MAGENTA);
		Drawable c3 = shapeFac.makeTriangle(10, 5, 5, 'O', java.awt.Color.MAGENTA,"N");
		Container c = shapeFac.makeContainer();
		String expected = """
				{"Container": [				
				]}""";				
		assertEquals(expected, c.toStringRecursive());
		c.add(c1);
		String expected1 = """
				{"Container": [				
				 {"ColouredTriangle": {"x": 10, "y": 15, "size": 5, "char": "O", "colour": "MAGENTA", "dir": "NE"}}
				]}""";				
		assertEquals(expected1, c.toStringRecursive());
		c.add(c2);
		String expected2 = """
				{"Container": [				
				 {"ColouredTriangle": {"x": 10, "y": 15, "size": 5, "char": "O", "colour": "MAGENTA", "dir": "NE"}},
				 {"ColouredSquare": {"x": 15, "y": 5, "size": 10, "char": "O", "colour": "MAGENTA"}}
				]}""";				
		assertEquals(expected2, c.toStringRecursive());
		c.add(c3);
		String expected3 = """
				{"Container": [				
				 {"ColouredTriangle": {"x": 10, "y": 15, "size": 5, "char": "O", "colour": "MAGENTA", "dir": "NE"}},
				 {"ColouredSquare": {"x": 15, "y": 5, "size": 10, "char": "O", "colour": "MAGENTA"}},
				 {"Container": [
				  {"ColouredTriangle": {"x": 10, "y": 5, "size": 5, "char": "O", "colour": "MAGENTA", "dir": "SE"}},
				  {"ColouredTriangle": {"x": 15, "y": 6, "size": 4, "char": "O", "colour": "MAGENTA", "dir": "SW"}}
				 ]}
				]}""";				
		assertEquals(expected3, c.toStringRecursive());
	}

	@Test
	public void testContinerNonRecursive() {

		Drawable c1 = shapeFac.makeTriangle(10, 15, 5, 'O', java.awt.Color.MAGENTA,"NE");
		Drawable c2 = shapeFac.makeSquare(10, 15, 5, 'O', java.awt.Color.MAGENTA);
		Container c = shapeFac.makeContainer();
		String expected = """
				{"Container": [...]}""";
		assertEquals(expected, c.toString());
		c.add(c1);
		assertEquals(expected, c.toString());
		c.add(c2);
		assertEquals(expected, c.toString());
	}
	
	@Test
	public void testIterator() {

		var container = shapeFac.makeContainer();
		container.add(shapeFac.makeTriangle(10,0,3,'&',java.awt.Color.YELLOW,"S"));
		container.add(shapeFac.makeText(6,3,"Happy new year", java.awt.Color.CYAN));
		container.add(shapeFac.makeCircle(0,1,5, '*', java.awt.Color.RED));
		container.add(shapeFac.makeCircle(22,1,5, '#', java.awt.Color.MAGENTA));
		container.add(shapeFac.makeTriangle(10,4,3,'%',java.awt.Color.GREEN,"N"));

		String expected = """
				{"Container": [...]}
				{"ColouredText": {"x": 6, "y": 3, "text": "Happy new year", "colour": "CYAN"}}
				{"ColouredCircle": {"x": 0, "y": 1, "size": 5, "char": "*", "colour": "RED"}}
				{"ColouredCircle": {"x": 22, "y": 1, "size": 5, "char": "#", "colour": "MAGENTA"}}
				{"Container": [...]}
				""";
		String part[] = expected.split("\n");

		Iterator<Drawable> it = ((CompoundShape) container).children().iterator();
		int i = 0;
		while(it.hasNext()) {
			Drawable d = it.next();
			assertEquals(part[i++], d.toString());
		}
	}


	@Test
	public void testRecursiveIterator() {

		var container = shapeFac.makeContainer();
		container.add(shapeFac.makeTriangle(10,0,3,'&',java.awt.Color.YELLOW,"S"));
		container.add(shapeFac.makeText(6,3,"Happy new year", java.awt.Color.CYAN));
		container.add(shapeFac.makeCircle(0,1,5, '*', java.awt.Color.RED));
		container.add(shapeFac.makeCircle(22,1,5, '#', java.awt.Color.MAGENTA));
		container.add(shapeFac.makeTriangle(10,4,3,'%',java.awt.Color.GREEN,"N"));

		String expected = """
				{"Container": [...]}
				{"Container": [...]}
				{"ColouredTriangle": {"x": 10, "y": 0, "size": 3, "char": "&", "colour": "YELLOW", "dir": "NE"}}
				{"ColouredTriangle": {"x": 13, "y": 0, "size": 2, "char": "&", "colour": "YELLOW", "dir": "NW"}}
				{"ColouredText": {"x": 6, "y": 3, "text": "Happy new year", "colour": "CYAN"}}
				{"ColouredCircle": {"x": 0, "y": 1, "size": 5, "char": "*", "colour": "RED"}}
				{"ColouredCircle": {"x": 22, "y": 1, "size": 5, "char": "#", "colour": "MAGENTA"}}
				{"Container": [...]}
				{"ColouredTriangle": {"x": 10, "y": 4, "size": 3, "char": "%", "colour": "GREEN", "dir": "SE"}}
				{"ColouredTriangle": {"x": 13, "y": 5, "size": 2, "char": "%", "colour": "GREEN", "dir": "SW"}}
				""";
		String part[] = expected.split("\n");

		Iterator<Drawable> it = ((Container) container).recursiveIterator();
		int i = 0;
		while(it.hasNext()) {
			Drawable d = it.next();
			assertEquals(part[i++], d.toString());
		}
	}

	@Test
	public void testRecursiveIterator2() {

		var container = shapeFac.makeContainer();
		container.add(shapeFac.makeTriangle(10,0,3,'&',java.awt.Color.YELLOW,"S"));
		container.add(shapeFac.makeText(6,3,"Happy new year", java.awt.Color.CYAN));
		container.add(shapeFac.makeCircle(0,1,5, '*', java.awt.Color.RED));
		container.add(shapeFac.makeCircle(22,1,5, '#', java.awt.Color.MAGENTA));
		container.add(shapeFac.makeTriangle(10,4,3,'%',java.awt.Color.GREEN,"N"));

		String expected = """
				{"Container": [...]}
				{"Container": [...]}
				{"ColouredTriangle": {"x": 10, "y": 0, "size": 3, "char": "&", "colour": "YELLOW", "dir": "NE"}}
				{"ColouredTriangle": {"x": 13, "y": 0, "size": 2, "char": "&", "colour": "YELLOW", "dir": "NW"}}
				{"ColouredText": {"x": 6, "y": 3, "text": "Happy new year", "colour": "CYAN"}}
				{"ColouredCircle": {"x": 0, "y": 1, "size": 5, "char": "*", "colour": "RED"}}
				{"ColouredCircle": {"x": 22, "y": 1, "size": 5, "char": "#", "colour": "MAGENTA"}}
				{"Container": [...]}
				{"ColouredTriangle": {"x": 10, "y": 4, "size": 3, "char": "%", "colour": "GREEN", "dir": "SE"}}
				{"ColouredTriangle": {"x": 13, "y": 5, "size": 2, "char": "%", "colour": "GREEN", "dir": "SW"}}
				""";
		String part[] = expected.split("\n");

		Iterator<Drawable> it = ((Container) container).recursiveIterator2();
		int i = 0;
		while(it.hasNext()) {
			Drawable d = it.next();
			assertEquals(part[i++], d.toString());
		}
	}

}

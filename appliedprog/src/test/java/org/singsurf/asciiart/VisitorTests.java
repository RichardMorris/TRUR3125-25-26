package org.singsurf.asciiart;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.singsurf.asciiart.visitors.BoundChecker;
import org.singsurf.asciiart.visitors.BoundFinder;
import org.singsurf.asciiart.visitors.BoundFinder.Box;
import org.singsurf.asciiart.visitors.TextExtractor;
import org.singsurf.asciiart.visitors.XMLVisitor;

class VisitorTests {

	private ColouredShapeFactory shapeFac;

	@BeforeEach
	public void setUp() throws Exception {
		this.shapeFac = new ColouredShapeFactory();
	}


	@Test
	public void testExtractText() {

		Drawable c = shapeFac.makeText(10, 15, "Hello", java.awt.Color.CYAN);
		String expected = "Hello";
		TextExtractor tv = new TextExtractor();
		List<String> list = tv.extractText(c);
		assertEquals(1, list.size());
		assertEquals(expected, list.get(0));
	}

	@Test
	public void testBoundChecker() {
		Drawable c = shapeFac.makeSquare(10, 0, 0, 'O', java.awt.Color.MAGENTA);
		BoundChecker bc = new BoundChecker();
		assertTrue(bc.checkBounds(c, 0, 0, 10, 10));
		assertFalse(bc.checkBounds(c, 1, 0, 10, 10));
		assertFalse(bc.checkBounds(c, 0, 1, 10, 10));
		assertFalse(bc.checkBounds(c, 0, 0, 9, 10));
		assertFalse(bc.checkBounds(c, 0, 0, 10, 9));
		
    	var container = shapeFac.makeContainer();
    	container.add(shapeFac.makeTriangle(10,0,3,'&',java.awt.Color.YELLOW,"S"));
    	container.add(shapeFac.makeText(6,3,"Happy new year", java.awt.Color.CYAN));
    	container.add(shapeFac.makeCircle(0,1,5, '*', java.awt.Color.RED));
    	container.add(shapeFac.makeCircle(22,1,5, '#', java.awt.Color.MAGENTA));
    	container.add(shapeFac.makeTriangle(10,4,3,'%',java.awt.Color.GREEN,"N"));
    	assertTrue(bc.checkBounds(container, 0, 0, 27, 7));
    	assertTrue(bc.checkBounds(container, 0, 0, 27, 7));
	}

	@Test
	public void testBoundFinder() {
		Drawable c = shapeFac.makeSquare(10, 0, 0, 'O', java.awt.Color.MAGENTA);
		BoundFinder bf = new BoundFinder();
		Box box = bf.findBounds(c);
		Box expected = new Box(0, 0, 10, 10);
		assertEquals(expected, box);
    	var container = shapeFac.makeContainer();
    	container.add(shapeFac.makeTriangle(10,0,3,'&',java.awt.Color.YELLOW,"S"));
    	container.add(shapeFac.makeText(6,3,"Happy new year", java.awt.Color.CYAN));
    	container.add(shapeFac.makeCircle(0,1,5, '*', java.awt.Color.RED));
    	container.add(shapeFac.makeCircle(22,1,5, '#', java.awt.Color.MAGENTA));
    	container.add(shapeFac.makeTriangle(10,4,3,'%',java.awt.Color.GREEN,"N"));
    	Box box1 = bf.findBounds(container);
    	Box expected1 = new Box(0, 0, 27, 7);
    	assertEquals(expected1, box1);
	}
	
	@Nested
	class XMLVisitorTests {
		XMLVisitor xmlVisitor;
		@BeforeEach
		public void setUp() throws Exception {
			xmlVisitor = new XMLVisitor();
		}
		
		@Test
		public void testSquare() {
			Drawable c = shapeFac.makeSquare(10, 15, 5, 'O', java.awt.Color.MAGENTA);
			String expected = """
					<Square x="15" y="5" colour="MAGENTA" symbol="O" size="10"/>
					""";
			String result = xmlVisitor.toXML(c);
			assertEquals(expected, result);
		}
		
		@Test
		public void testTriangle() {
			Drawable c = shapeFac.makeTriangle(10, 15, 5, 'O', java.awt.Color.MAGENTA,"NE");
			String expected = """
					<Triangle x="10" y="15" colour="MAGENTA" symbol="O" orientation="NE" size="5"/>
					""";
			String result = xmlVisitor.toXML(c);
			assertEquals(expected, result);
		}
		
		@Test
		public void testCircle() {
			Drawable c = shapeFac.makeCircle(10, 15, 5, 'O', java.awt.Color.MAGENTA);
			String expected = """
					<Circle x="10" y="15" colour="MAGENTA" symbol="O" size="5"/>
					""";
			String result = xmlVisitor.toXML(c);
			assertEquals(expected, result);
		}
		
		@Test
		public void testText() {
			Drawable c = shapeFac.makeText(10, 15, "Hello", java.awt.Color.CYAN);
			String expected = """
					<Text x="10" y="15" text="Hello"/>
					""";
			String result = xmlVisitor.toXML(c);
			assertEquals(expected, result);
		}

		@Test
		public void testContainer() {

	    	var container = shapeFac.makeContainer();
	    	container.add(shapeFac.makeTriangle(10,0,3,'&',java.awt.Color.YELLOW,"S"));
	    	container.add(shapeFac.makeText(6,3,"Happy new year", java.awt.Color.CYAN));
	    	container.add(shapeFac.makeCircle(0,1,5, '*', java.awt.Color.RED));
	    	container.add(shapeFac.makeCircle(22,1,5, '#', java.awt.Color.MAGENTA));
	    	container.add(shapeFac.makeTriangle(10,4,3,'%',java.awt.Color.GREEN,"N"));
			
			XMLVisitor xmlVisitor = new XMLVisitor();
			String result = xmlVisitor.toXML(container);
			String expected = """
<Container>
 <Container>
  <Triangle x="10" y="0" colour="YELLOW" symbol="&" orientation="NE" size="3"/>
  <Triangle x="13" y="0" colour="YELLOW" symbol="&" orientation="NW" size="2"/>
 </Container>
 <Text x="6" y="3" text="Happy new year"/>
 <Circle x="0" y="1" colour="RED" symbol="*" size="5"/>
 <Circle x="22" y="1" colour="MAGENTA" symbol="#" size="5"/>
 <Container>
  <Triangle x="10" y="4" colour="GREEN" symbol="%" orientation="SE" size="3"/>
  <Triangle x="13" y="5" colour="GREEN" symbol="%" orientation="SW" size="2"/>
 </Container>
</Container>
""";
			assertEquals(expected, result);
		}
	}
	

}

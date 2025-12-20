package org.singsurf.asciiart;

import org.singsurf.asciiart.shapes.Container;
import org.singsurf.asciiart.visitors.PrintVisitorWithCommas;
import org.singsurf.asciiart.visitors.SimplePrintVisitor;
import org.singsurf.asciiart.visitors.XMLVisitor;

public class VisitorMain {
    Drawable scene; // An expandable list of objects
    ShapeFactory shapeFac;
    Renderer renderer;
    /**
     * Constructor, uses the coloured shape factory
     * and a coloured renderer.
     */
    public VisitorMain() { 
        shapeFac = new ColouredShapeFactory();
        scene = new Container();
        renderer = new ColouredRenderer(40, 10);
    }

    
    /**
     * Sets up the scene. 
     * This is better as a separate method than in the constructor.
     */
    public void createScene() {
    	var container = shapeFac.makeContainer();
    	container.add(shapeFac.makeTriangle(10,0,3,'&',java.awt.Color.YELLOW,"S"));
    	container.add(shapeFac.makeText(6,3,"Happy new year", java.awt.Color.CYAN));
    	container.add(shapeFac.makeCircle(0,1,5, '*', java.awt.Color.RED));
    	container.add(shapeFac.makeCircle(22,1,5, '#', java.awt.Color.MAGENTA));
    	container.add(shapeFac.makeTriangle(10,4,3,'%',java.awt.Color.GREEN,"N"));
    	scene = container;
    }

    /**
      * Display all objects
      */
    public void display() {
        renderer.display(scene);
    }

    /**
	 * Print all objects in the scene using a recursive iterator.
	 * Here we have to get the iterator explicitly and use
	 * hasNext() and next() methods in a while loop.
	 */
    public void printSceneRecursive() {
        System.out.println("PrintVisitorWithCommas:");
//    	SimplePrintVisitor pv = new SimplePrintVisitor();
//    	IndentedPrintVisitor pv1 = new IndentedPrintVisitor();
    	PrintVisitorWithCommas pv2 = new PrintVisitorWithCommas();
    	pv2.print(scene);

	}

	private void printScene() {
        System.out.println("SimplePrintVisitor:");
    	SimplePrintVisitor pv = new SimplePrintVisitor();
    	pv.print(scene);
	}
	
	private void printXML() {
		System.out.println("XMLVisitor:");
		XMLVisitor pv = new XMLVisitor();
		System.out.println(pv.toXML(scene));
	}
    /**
     * Changes the shape factory
     */
    public void setShapeFactory(ShapeFactory fac) {
        shapeFac = (ShapeFactory) fac;
    }


    public static void main(String[] args) {
        VisitorMain myapp = new VisitorMain(); // build the app
        myapp.createScene();
        myapp.display(); 
        myapp.printScene();
        myapp.printSceneRecursive();
        myapp.printXML();
    }


}

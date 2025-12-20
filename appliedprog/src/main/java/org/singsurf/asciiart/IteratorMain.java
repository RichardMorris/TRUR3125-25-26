package org.singsurf.asciiart;

import java.util.Iterator;

import org.singsurf.asciiart.shapes.Container;

public class IteratorMain {
    Drawable scene; // An expandable list of objects
    ShapeFactory shapeFac;
    Renderer renderer;
    /**
     * Constructor, uses the coloured shape factory
     * and a coloured renderer.
     */
    public IteratorMain() { 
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
    	container.add(shapeFac.makeTriangle(10,4,3,'%',java.awt.Color.GREEN,"N"));
    	container.add(shapeFac.makeText(6,3,"Happy new year", java.awt.Color.CYAN));
    	container.add(shapeFac.makeCircle(0,1,5, '*', java.awt.Color.RED));
    	container.add(shapeFac.makeCircle(22,1,5, '#', java.awt.Color.MAGENTA));
    	scene = container;
    }

    /**
      * Display all objects
      */
    public void display() {
        renderer.display(scene);
    }

    /** 
     * Print the all objects in the scene.
     * We can use the {@code for(var d: (Container) scene) { ... }}
     * syntax because Container implements Iterable, the loop first
	 * calls the {@code iterator()} method to get an Iterator object,
	 * then repeatedly calls {@code hasNext()} and {@code next()}.
     */
    public void printScene() {
    	for(var d: ((CompoundShape) scene).children()) {
 			System.out.println(d);
		}
	}

    /**
	 * Print all objects in the scene using a recursive iterator.
	 * Here we have to get the iterator explicitly and use
	 * hasNext() and next() methods in a while loop.
	 */
    public void printSceneRecursive() {
    	Iterator<Drawable> it = ((Container) scene).recursiveIterator();
    	while(it.hasNext()) {
    		Drawable d = it.next();
			System.out.println(d);
		}
	}

    /**
     * Changes the shape factory
     */
    public void setShapeFactory(ShapeFactory fac) {
        shapeFac = (ShapeFactory) fac;
    }


    public static void main(String[] args) {
        IteratorMain myapp = new IteratorMain(); // build the app
        myapp.createScene();
        myapp.display(); 
        System.out.println("Non-recursive print:");
        myapp.printScene();
        System.out.println("Recursive print:");
        myapp.printSceneRecursive();
    }
}

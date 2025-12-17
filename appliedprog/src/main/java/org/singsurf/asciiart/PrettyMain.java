package org.singsurf.asciiart;

public class PrettyMain {
    Drawable scene; // An expandable list of objects
    ShapeFactory shapeFac;
    Renderer renderer;
    /**
     * Constructor, uses the coloured shape factory
     * and a coloured renderer.
     */
    public PrettyMain() { 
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
     * Changes the shape factory
     */
    public void setShapeFactory(ShapeFactory fac) {
        shapeFac = (ShapeFactory) fac;
    }


    public static void main(String[] args) {
        System.out.println("Using the ColouredRenderer");
        PrettyMain myapp = new PrettyMain(); // build the app
        myapp.createScene();
        myapp.display(); 
    }
}

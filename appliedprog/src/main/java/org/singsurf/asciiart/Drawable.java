package org.singsurf.asciiart;

public sealed interface Drawable permits Visitable{
    /**
     * Draw the object using the provided renderer.
     */
    void draw(Renderer r); 

}
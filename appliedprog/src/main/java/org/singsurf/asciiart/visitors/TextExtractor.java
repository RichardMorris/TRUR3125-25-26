package org.singsurf.asciiart.visitors;

import java.util.ArrayList;
import java.util.List;

import org.singsurf.asciiart.CompoundShape;
import org.singsurf.asciiart.Drawable;
import org.singsurf.asciiart.GeometricShape;
import org.singsurf.asciiart.ShapeVisitor;
import org.singsurf.asciiart.Visitable;

/**
 * Extract text from ColouredText shapes within a Drawable structure.
 * 
 * Passes a list of Strings as arguments and returns the same list populated with text found.
 */
public class TextExtractor implements ShapeVisitor<List<String>, List<String>> {

	public List<String> extractText(Drawable d) {
		Visitable v = (Visitable) d;
		var s = v.accept(this, new ArrayList<String>());
		return s;
	}

	@Override
	public List<String> visit(GeometricShape shape, List<String> list) {
		var prop = shape.getProperties();
		if(prop != null) {
			Object o = prop.get("text");
			if(o != null) {
				list.add(o.toString());
			}
		}
		return list;
	}


	@Override
	public List<String> visit(CompoundShape compoundShape, List<String> list) {
		StringBuilder sb = new StringBuilder();
		for(Drawable d : compoundShape.children()) {			
			Visitable v = (Visitable) d;
			var s = v.accept(this, list);
			sb.append(s);
		}
		return list;
	}





}

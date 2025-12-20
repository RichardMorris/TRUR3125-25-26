package org.singsurf.asciiart;

import java.util.Collections;
import java.util.Map;

public non-sealed interface CompoundShape extends Visitable {

	/**
	 * Get the type of the shape, e.g. "Container"
	 * @return type
	 */
	public String getType();

	/**
	 * Get the number of direct descendants children
	 * @return number of child shapes
	 */
	public int size();
	
	@Override
	public default <D,R> R accept(ShapeVisitor<D,R> visitor, D data) {
		return visitor.visit(this, data);
	}

	public default Map<String, String> getProperties() {
		return Collections.emptyMap();
	}

	Iterable<Drawable> children();
}

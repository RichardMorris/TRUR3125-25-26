package org.singsurf.asciiart.shapes;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.singsurf.asciiart.CompoundShape;
import org.singsurf.asciiart.Drawable;
import org.singsurf.asciiart.Renderer;

public class Container implements CompoundShape, Iterable<Drawable> {

	private final class RecursiveIterator implements Iterator<Drawable> {
		Iterator<Drawable> it = children.iterator();
		Iterator<Drawable> child_it = null;
		boolean done_self = false;

		@Override
		public boolean hasNext() {
			if(!done_self) {
				return true;
			}
			if(child_it != null) {
				if(child_it.hasNext()) {
					return true;
				}
			}
			return it.hasNext();
		}

		@Override
		public Drawable next() {
			if(!done_self) {
				done_self = true;
				return Container.this;
			}
			if(child_it != null) {
				if(child_it.hasNext()) {
					return child_it.next();
				} else {
					child_it = null;
				}
			}
			var d = it.next(); 
			if(d instanceof Container c) {
				child_it = c.recursiveIterator();
				return child_it.next();
			}
			return d;
		}
	}

	
	private final class RecursiveIterator2 implements Iterator<Drawable> {
		List<Iterator<Drawable>> itts = new ArrayList<>();
		boolean done_self = false;

		@Override
		public boolean hasNext() {
			if(!done_self) {
				return true;
			}
			for(int pos = itts.size() - 1;pos >= 0; --pos) {
				var cur = itts.get(pos);
				if(cur.hasNext()) {
					return true;
				}
			}
			return false;
		}

		@Override
		public Drawable next() {
			if(!done_self) {
				done_self = true;
				return Container.this;
			}
			for(int pos = itts.size() - 1;pos >= 0; --pos) {
				var cur = itts.get(pos);
				if(cur.hasNext()) {
					var d = cur.next();
					if(d instanceof Container c) {
						itts.add(c.iterator());
					}
					return d;
				} else {
					itts.remove(pos);
				}
			}
			throw new IllegalStateException("No more elements");
		}
	}

	List<Drawable> children;

    /** Sets up class so its in a usable state. */
    public Container() {
        children = new ArrayList<>();
    }
   
    // delegate method for adding a child

    public void add(Drawable child) {
        children.add(child);
    }

    @Override
    public void draw(Renderer r) {
        for(var child: children) {
            child.draw(r);
        }
    }

    /**
	 * Returns an iterator for the children of this container.
	 * Does not recurse into child containers or include this container.
	 * It would be simpler just to return {@code children.iterator()}) here.
	 */
	@Override
	public Iterator<Drawable> iterator() {
		return new Iterator<Drawable>() {
			int pos=0;
			/**
			 * Returns true if there are more children.
			 */
			@Override
			public boolean hasNext() {
				return pos < children.size();
			}
			/**
			 * Returns the next child.
			 * Should only be called if {@code hasNext()} returns true.
			 */
			@Override
			public Drawable next() {
				return children.get(pos++);
			}
		};	
	}
	/**
	 * Returns a recursive iterator for this container and its children.
	 * Includes this container and recurses into child containers.
	 */
	public Iterator<Drawable> recursiveIterator() {
		return new RecursiveIterator();	
	}
	/**
	 * Returns a recursive iterator for this container and its children.
	 * Includes this container and recurses into child containers.
	 * This version uses a stack of iterators rather than recursion.
	 */
	public Iterator<Drawable> recursiveIterator2() {
		return new RecursiveIterator2();	
	}

	/**
	 * Returns a string representation of this container.
	 * Does not include children
	 * @return {@code {"Container": [...]}
	 */
	@Override
	public String toString() {
		return "{\"Container\": [...]}";
	}

	/**
	 * Returns a string representation of this container and its children.
	 * Recurses into child containers.
	 * @return A JSON-like string representation of this container and its children.
	 */
	public Object toStringRecursive() {
		StringBuilder sb = new StringBuilder();
		toStringRecursive(0,sb);
		return sb.toString();
	}
	private void toStringRecursive(int indent, StringBuilder sb) {		
		sb.append(" ".repeat(indent));
		sb.append("{\"Container\": [");
		boolean first = true;
		for(Drawable d: children) {
			if(!first) {
				sb.append(",");
			}
			sb.append("\n");
			if(d instanceof Container c) {
				c.toStringRecursive(indent + 1,sb);
			} else {
				sb.append(" ".repeat(indent + 1));
				sb.append(d.toString());
			}
			first = false;
		}
		sb.append("\n");
		sb.append(" ".repeat(indent));
		sb.append("]}");
	}

	@Override
	public String getType() {
		return "Container";
	}

	@Override
	public int size() {
		return children.size();
	}
	
	
}
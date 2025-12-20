package org.singsurf.asciiart.visitors;

import java.util.Map;
import java.util.TreeMap;

import org.singsurf.asciiart.CompoundShape;
import org.singsurf.asciiart.Drawable;
import org.singsurf.asciiart.GeometricShape;
import org.singsurf.asciiart.ShapeVisitor;
import org.singsurf.asciiart.Visitable;

public class XMLVisitor implements ShapeVisitor<org.singsurf.asciiart.visitors.XMLVisitor.Context, StringBuilder> {
	static record Context (
		int indent,
		StringBuilder sb
		) {}
	
	public String toXML(Drawable d) {
		Visitable v = (Visitable) d;
		return v.accept(this, new Context(0, new StringBuilder())).toString();
	}

	@Override
	public StringBuilder visit(GeometricShape shape, Context context) {
		context.sb.append(" ".repeat(context.indent));
		context.sb.append("<");
		context.sb.append(shape.getType());
		context.sb.append(" x=\"").append(shape.getPosX()).append("\"");
		context.sb.append(" y=\"").append(shape.getPosY()).append("\"");
		var cols = shape.getColorName();
		cols.ifPresent(c -> 
			context.sb.append(" colour=\"").append(c).append("\"")
		);
		var syms = shape.getSymbol();
		syms.ifPresent(s -> 
			context.sb.append(" symbol=\"").append(s).append("\"")
		);
		doProps(shape.getProperties(), context.sb());
		context.sb.append("/>\n");
		return context.sb;
	}

	@Override
	public StringBuilder visit(CompoundShape shape, Context context) {
		context.sb.append(" ".repeat(context.indent));
		context.sb.append("<");
		context.sb.append(shape.getType());
		doProps(shape.getProperties(), context.sb);
		context.sb.append(">\n");
		for(Drawable d : shape.children()) {			
			Visitable v = (Visitable) d;
			v.accept(this, new Context(context.indent + 1, context.sb));
		}
		context.sb.append(" ".repeat(context.indent));
		context.sb.append("</").append(shape.getType()).append(">\n");
		return context.sb;
	}

	private void doProps(Map<String, String> props, StringBuilder sb) {
		if(props != null && !props.isEmpty()) {
			var tm = new TreeMap<>(props);
			for(var entry : tm.entrySet()) {
				sb.append(" ").append(entry.getKey()).append("=\"").append(entry.getValue()).append("\"");
			}
		}
	}


}

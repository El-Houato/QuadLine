package com.core.graph;

import com.core.segments.Segment;
import com.util.graph.GraphLabel;
import com.util.graph.Node;

/**
 * Main node type of the game.
 * It's a node extending Segment.
 * 
 * @author Maxence ABRILE
 * @since 2025-03-22
 */
public class QuadLineNode extends Node<Segment> {

	public QuadLineNode(int i, int j) {
		super(i, j);
	}

	public boolean isValid() {
		return true;
	}

	@Override
	public boolean equals(Object o) {
		if (!(o instanceof QuadLineNode))
			return false;

		QuadLineNode node = (QuadLineNode) o;

		return (this.coords[0] == node.coords[0]
				&& this.coords[1] == node.coords[1]);
	}

	@Override
	public String toString() {
		final String firstLine = "Node: (" + this.coords[0] + ", " + this.coords[1] + ")"
				+ (this.currentContent != null ? ": has segment" : "");

		String links = "";

		for (GraphLabel key : this.paths.keySet()) {
			final Node<Segment> linkedNode = this.paths.get(key);

			links += "\t" + key + " -> Node: (" + linkedNode.getIPos() + ", " + linkedNode.getJPos() + ")\n";
		}

		return firstLine + "\n" + links;
	}

	public void clear() {
		this.currentContent = null;
		this.paths.clear();
	}

	public QuadLineNode deepCopy() {
		QuadLineNode copy = new QuadLineNode(this.getIPos(), this.getJPos());
		Segment segment = this.getCurrentContent();
		if (segment != null) {
			copy.setContent((Segment) segment.clone());
		}

		return copy;
	}

	public void copyFrom(QuadLineNode other) {
		Segment segment = other.getCurrentContent();
		this.setContent(segment != null ? (Segment) segment.clone() : null);
	}

}
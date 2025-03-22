package com.core.graph;

import com.util.graph.*;

import com.core.segments.Segment;
import com.core.segments.SegmentType;

import java.util.HashMap;
import java.util.Map;

/**
 * A node representing the garage (where segments have to go)
 * 
 * @author Maxence ABRILE
 * @since 2025-03-22
*/
public class QuadLineGarageNode extends QuadLineNode {
	private SegmentType segmentTypeAccepted;

	public QuadLineGarageNode(int i, int j, SegmentType segmentTypeAccepted) {
		super(i, j);

		this.segmentTypeAccepted = segmentTypeAccepted;
	}

	public QuadLineGarageNode(int i, int j) {
		this(i, j, SegmentType.ZERO);
	}

	@Override
	public boolean isValid() {
		// Warning:
		// this.currentContent is a Segment because this class
		// extends QuadLineNode which only uses Segments

		if (this.currentContent == null) return false;
		return this.currentContent.getType() == this.segmentTypeAccepted;
	}

	// Displaying methods
	@Override
	public String toString() {
		final String firstLine = "Garage Node: (" + this.coords[0] + ", " + this.coords[1] + ")" + (this.currentContent != null ? ": has segment" : "");

		String links = "";

		for (GraphLabel key : this.paths.keySet()) {
			final Node linkedNode = this.paths.get(key);

			links += "\t" + key + " -> Node: (" + linkedNode.getIPos() + ", " + linkedNode.getJPos() + ")\n";
		}

		return firstLine + "\n" + links;
	}
}
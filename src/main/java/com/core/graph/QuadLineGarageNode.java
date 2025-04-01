package com.core.graph;

import com.util.graph.*;

import com.core.segments.SegmentType;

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
		this(i, j, SegmentType.ONE);
	}

	public SegmentType getSegmentTypeAccepted() { return this.segmentTypeAccepted; }

	@Override
	public boolean isValid() {
		System.out.println("Vérification du garage : " + this);
		System.out.println("Contenu actuel : " + this.currentContent);
		return this.currentContent != null;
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
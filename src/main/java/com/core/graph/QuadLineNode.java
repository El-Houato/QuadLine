package com.core.graph;

import com.util.graph.*;

import com.core.segments.Segment;
import com.core.segments.SegmentType;

import java.util.HashMap;
import java.util.Map;

public class QuadLineNode extends Node<Segment> {

	public QuadLineNode(int i, int j) {
		super(i, j);

		// To test
		if (i == 3 && j == 4) {
			this.currentContent = new Segment(SegmentType.ZERO, false);
		}
	}

	// TODO: Maybe false, depends of if the level can have more segments than garage or not
	public boolean isValid() { return true; }

	@Override
	public boolean equals(Object o) {
		if (!(o instanceof QuadLineNode)) return false;

		QuadLineNode node = (QuadLineNode) o;

		return (
			this.coords[0] == node.coords[0]
			&& this.coords[1] == node.coords[1]
		);
	}
}
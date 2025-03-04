package com.core.graph;

import com.core.segments.Segment;
import com.core.segments.SegmentType;

import java.util.HashMap;
import java.util.Map;

public class QuadLineNode extends Node<Segment> {

	public QuadLineNode(int i, int j) {
		super(i, j);
	}

	@Override
	public boolean equals(Object o) {
		if (!(o instanceof Node)) return false;

		Node node = (Node) o;

		return (
			this.coords[0] == node.coords[0]
			&& this.coords[1] == node.coords[1]
		);
	}

}
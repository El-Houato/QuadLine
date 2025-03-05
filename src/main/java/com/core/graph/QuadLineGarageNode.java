package com.core.graph;

import com.util.graph.*;

import com.core.segments.Segment;
import com.core.segments.SegmentType;

import java.util.HashMap;
import java.util.Map;

public class QuadLineGarageNode extends QuadLineNode {
	private SegmentType segmentTypeAccepted;

	public QuadLineGarageNode(int i, int j, SegmentType segmentTypeAccepted) {
		super(i, j);

		this.segmentTypeAccepted = segmentTypeAccepted;
	}

	public QuadLineGarageNode(int i, int j) {
		this(i, j, null);
	}

	@Override
	public boolean isValid() {
		// Warning:
		// this.currentContent is a Segment because this class
		// extends QuadLineNode which only uses Segments

		return this.currentContent.getType() == this.segmentTypeAccepted;
	}
}
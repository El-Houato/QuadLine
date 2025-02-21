package com.core.segments;

public class Segment {
	private final SegmentType type;
	private final boolean isHeavy;

	public Segment(SegmentType type, boolean isHeavy) {
		this.type = type;
		this.isHeavy = isHeavy;
	}

	public SegmentType getType(){
		return this.type;
	}

	// Getters
	public boolean isHeavy() {
		return this.isHeavy;
	}
}

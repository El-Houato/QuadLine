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

	public Segment(int type, boolean isHeavy) {
		switch (type) {
			case 1: {
				this.type = SegmentType.ONE;
				break;
			}
			case 2: {
				this.type = SegmentType.TWO;
				break;
			}
			case 3: {
				this.type = SegmentType.THREE;
				break;
			}
			default: {
				this.type = SegmentType.ZERO;
				break;
			}
		}

		this.isHeavy = isHeavy;
	}

	// Getters
	public boolean getIsHeavy() {
		return this.isHeavy;
	}
}

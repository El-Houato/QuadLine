package com.core.segments;

/**
 * Implements a Segment with a type and his heavyness.
 * (Remember, an heavy segment has different properties)
 * 
 * @author Maxence ABRILE
 * @author Mohamed IBRIR
 * @since 2025-03-22 
*/
public class Segment implements Cloneable{
	private final SegmentType type;
	private final boolean isHeavy;

	public Segment(SegmentType type, boolean isHeavy) {
		this.type = type;
		this.isHeavy = isHeavy;
	}

	public SegmentType getType(){
		return this.type;
	}

	public int getValue(){
		return this.type.getType();
	}

	// Getters
	public boolean isHeavy() {
		return this.isHeavy;
	}

	@Override
	public Segment clone() {
	    try {
	        return (Segment) super.clone();
	    } catch (CloneNotSupportedException e) {
	        throw new AssertionError();
	    }
	}
}

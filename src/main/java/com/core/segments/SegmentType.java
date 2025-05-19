package com.core.segments;

/**
 * Enum of all segment types.
 * 
 * @author Maxence ABRILE
 * @author Sarah El MAHBOUB
 * @author Mohamed IBRIR
 * @since 2025-03-22
 */
public enum SegmentType {

	ZERO(0),
	ONE(1),
	TWO(2),
	THREE(3),
	KEY(4);

	private final int value;

	SegmentType(int value) {
		this.value = value;
	}

	public int getType() {
		return this.value;
	}

	public static SegmentType fromValue(int value) {
		for (SegmentType type : values()) {
			if (type.value == value) {
				return type;
			}
		}
		return ZERO;
	}
}

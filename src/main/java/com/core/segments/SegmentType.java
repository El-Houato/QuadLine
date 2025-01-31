package com.core.segments;

public enum SegmentType {

    ZERO(0),
    ONE(1),
    TWO(2),
    THREE(3);

    private final int value;

    private SegmentType(int value) {
        this.value = value;
    }

    public int getType() { return this.value; }
}

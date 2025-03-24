package com.core.tiles;

import com.core.segments.Segment;

public class DoublerTile extends Tile{
	private boolean used;
	private Segment secondCurrentSegment;

	public DoublerTile(int i, int j, int sides) {
		super(i, j, sides);
		this.used = false;
	}

	public void duplicate() {
		if (!used) {

		}
	}
}

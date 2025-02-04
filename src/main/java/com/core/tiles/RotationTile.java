package com.core.tiles;

import com.core.graph.*;

public class RotationTile extends Tile {
	private Tile.DirectionType directionType = null;

	public RotationTile(int i, int j, int sides) {
		super(i, j, sides);
	}

	// TransitionTile logic
	@Override
	public void bind(Graph g) {
		/* The method has to correspond with the 
		 * rotation movement.
		*/
	}

	@Override
	public void execute(int i, int j, boolean isDirect) {
		/* The method has to correspond with the 
		 * rotation movement.
		*/
	}
}
